import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;

public class Transaction {
    private String transactionId;
    private Member member;
    private Book book;
    private String borrowDate;
    private String dueDate;
    private String returnDate;
    private long daysLate;
    private double lateFee;
    private static int totalTransactions;
    private static final double LATE_FEE_PER_DAY = 2000.0;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final String CURRENT_DATE = "05-12-2025";

    public Transaction(Member member, Book book, String borrowDate, int borrowDurationDays) {
        if (member == null || book == null || book.getBookId() == null || member.getMemberId() == null || !isValidDateFormat(borrowDate)) {
            System.err.println("✗ Error: Gagal membuat transaksi. Data anggota/buku tidak valid atau format tanggal pinjam salah.");
            return;
        }

        if (!book.borrowBook()) {
            System.err.println("✗ Error: Transaksi dibatalkan karena buku tidak tersedia.");
            return;
        }

        totalTransactions++;
        this.transactionId = String.format("TRX%03d", totalTransactions);
        this.member = member;
        this.book = book;
        this.borrowDate = borrowDate;

        try {
            LocalDate bDate = LocalDate.parse(borrowDate, DATE_FORMATTER);
            LocalDate dDate = bDate.plusDays(borrowDurationDays);
            this.dueDate = dDate.format(DATE_FORMATTER);
        } catch (DateTimeParseException e) {
            System.err.println("✗ Error Internal: Kesalahan saat menghitung tanggal jatuh tempo.");
            totalTransactions--;
            this.transactionId = null;
        }

        this.returnDate = null;
        this.daysLate = 0;
        this.lateFee = 0.0;
    }

    private boolean isValidDateFormat(String dateString) {
        if (dateString == null) return false;
        try {
            LocalDate.parse(dateString, DATE_FORMATTER);
            return true;
        } catch (DateTimeParseException e) {
            System.err.println("✗ Error: Format tanggal harus valid (DD-MM-YYYY).");
            return false;
        }
    }

    private boolean isReturnDateValid(String returnDate) {
        if (!isValidDateFormat(returnDate)) return false;
        try {
            LocalDate rDate = LocalDate.parse(returnDate, DATE_FORMATTER);
            LocalDate bDate = LocalDate.parse(borrowDate, DATE_FORMATTER);
            if (rDate.isBefore(bDate)) {
                System.err.println("✗ Error: returnDate tidak boleh sebelum borrowDate.");
                return false;
            }
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public boolean processReturn(String returnDate) {
        if (transactionId == null) return false;
        if (this.returnDate != null) {
            System.out.println("✗ Transaksi sudah selesai diproses.");
            return false;
        }

        if (!isReturnDateValid(returnDate)) {
            return false;
        }

        this.returnDate = returnDate;

        book.returnBook();

        try {
            LocalDate rDate = LocalDate.parse(this.returnDate, DATE_FORMATTER);
            LocalDate dDate = LocalDate.parse(this.dueDate, DATE_FORMATTER);

            if (rDate.isAfter(dDate)) {
                this.daysLate = ChronoUnit.DAYS.between(dDate, rDate);
                calculateLateFee();
            } else {
                this.daysLate = 0;
                this.lateFee = 0.0;
            }

            return true;
        } catch (DateTimeParseException e) {
            System.err.println("✗ Error Internal: Kesalahan saat menghitung hari terlambat.");
            return false;
        }
    }

    public void calculateLateFee() {
        if (transactionId == null) return;
        if (daysLate > 0) {
            double baseFee = daysLate * LATE_FEE_PER_DAY;
            double discount = member.getMembershipDiscount();
            this.lateFee = baseFee * (1 - discount);
        } else {
            this.lateFee = 0.0;
        }
    }

    public void displayTransaction() {
        if (transactionId == null) return;
        DecimalFormat currencyFormat = new DecimalFormat("Rp #,##0");
        String status = getTransactionStatus();
        String emoji = status.contains("Terlambat") ? "⚠️" : (status.contains("Selesai") ? "✓" : "");

        System.out.println("--------------------------------------------");
        System.out.println(String.format("[%s] %s %s", transactionId, status.toUpperCase(), emoji));
        System.out.println(String.format("Peminjam\t: %s (%s) - %s", member.getName(), member.getMemberId(), member.getMembershipType()));
        System.out.println(String.format("Buku\t\t: %s (%s)", book.getTitle(), book.getBookId()));
        System.out.println(String.format("Tgl Pinjam\t: %s", borrowDate));
        System.out.println(String.format("Tgl Tempo\t: %s", dueDate));

        if (returnDate != null) {
            System.out.println(String.format("Tgl Kembali\t: %s", returnDate));
            System.out.println(String.format("Terlambat\t: %d hari", daysLate));
            String feeDetail = String.format("%s (%s - diskon %s)",
                    currencyFormat.format(lateFee),
                    currencyFormat.format(daysLate * LATE_FEE_PER_DAY),
                    new DecimalFormat("0.#%").format(member.getMembershipDiscount()));
            System.out.println(String.format("Denda\t\t: %s", (lateFee > 0 ? feeDetail : currencyFormat.format(0))));
        } else {
            String statusDetail = isOverdue(CURRENT_DATE) ? "LEWAT JATUH TEMPO" : String.format("%d hari lagi", ChronoUnit.DAYS.between(LocalDate.parse(CURRENT_DATE, DATE_FORMATTER), LocalDate.parse(dueDate, DATE_FORMATTER)));
            System.out.println(String.format("Status\t\t: Masih Dipinjam (%s)", statusDetail));
        }
    }

    public boolean isOverdue(String currentDate) {
        if (transactionId == null || returnDate != null) return false;
        if (!isValidDateFormat(currentDate)) return false;

        try {
            LocalDate cDate = LocalDate.parse(currentDate, DATE_FORMATTER);
            LocalDate dDate = LocalDate.parse(dueDate, DATE_FORMATTER);

            return cDate.isAfter(dDate);
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public String getTransactionStatus() {
        if (transactionId == null) return "INVALID";
        if (returnDate != null) {
            try {
                LocalDate rDate = LocalDate.parse(returnDate, DATE_FORMATTER);
                LocalDate dDate = LocalDate.parse(dueDate, DATE_FORMATTER);
                return rDate.isAfter(dDate) ? "Selesai - Terlambat" : "Selesai - Tepat Waktu";
            } catch (DateTimeParseException e) {
                return "Selesai";
            }
        } else {
            return isOverdue(CURRENT_DATE) ? "Terlambat" : "Aktif";
        }
    }

    public static int getTotalTransactions() {
        return totalTransactions;
    }

    public String getTransactionId() { return transactionId; }
    public Member getMember() { return member; }
    public Book getBook() { return book; }
    public String getBorrowDate() { return borrowDate; }
    public String getDueDate() { return dueDate; }
    public String getReturnDate() { return returnDate; }
    public long getDaysLate() { return daysLate; }
    public double getLateFee() { return lateFee; }
    public void setReturnDate(String returnDate) { this.returnDate = returnDate; }
    public void setDaysLate(long daysLate) { this.daysLate = daysLate; }
    public void setLateFee(double lateFee) { this.lateFee = lateFee; }

    public static double getLateFeePerDay() {
        return LATE_FEE_PER_DAY;
    }
}