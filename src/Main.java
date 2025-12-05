import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        DecimalFormat currencyFormat = new DecimalFormat("Rp #,##0");
        Map<String, Member> members = new HashMap<>();
        Map<String, Book> books = new HashMap<>();
        Map<String, Transaction> transactions = new HashMap<>();

        System.out.println("============================================");
        System.out.println("LIBRARY MANAGEMENT SYSTEM");
        System.out.println("============================================");

        System.out.println("\n=== REGISTRASI ANGGOTA ===");
        Member m1 = new Member("Alice Johnson", "alice.j@email.com", "081234567890", 2020, "Platinum");
        Member m2 = new Member("Bob Smith", "bob.smith@email.com", "081298765432", 2022, "Gold");
        Member m3 = new Member("Charlie Brown", "charlie.b@email.com", "081223456789", 2024, "Silver");
        Member m4 = new Member("Diana Prince", "diana.p@email.com", "081287654321", 2021, "Gold");

        if (m1.getMemberId() != null) { members.put(m1.getMemberId(), m1); System.out.println("✓ Anggota berhasil ditambahkan: " + m1.getMemberId() + " - " + m1.getName() + " (" + m1.getMembershipType() + ")"); }
        if (m2.getMemberId() != null) { members.put(m2.getMemberId(), m2); System.out.println("✓ Anggota berhasil ditambahkan: " + m2.getMemberId() + " - " + m2.getName() + " (" + m2.getMembershipType() + ")"); }
        if (m3.getMemberId() != null) { members.put(m3.getMemberId(), m3); System.out.println("✓ Anggota berhasil ditambahkan: " + m3.getMemberId() + " - " + m3.getName() + " (" + m3.getMembershipType() + ")"); }
        if (m4.getMemberId() != null) { members.put(m4.getMemberId(), m4); System.out.println("✓ Anggota berhasil ditambahkan: " + m4.getMemberId() + " - " + m4.getName() + " (" + m4.getMembershipType() + ")"); }

        System.out.println("\n=== REGISTRASI BUKU ===");
        Book b1 = new Book("The Great Gatsby", "F. Scott Fitzgerald", "Fiction", 1925, 5);
        Book b2 = new Book("Clean Code", "Robert C. Martin", "Technology", 2008, 8);
        Book b3 = new Book("Sapiens", "Yuval Noah Harari", "History", 2011, 6);
        Book b4 = new Book("1984", "George Orwell", "Fiction", 1949, 4);
        Book b5 = new Book("The Pragmatic Programmer", "Hunt & Thomas", "Technology", 1999, 3);
        Book b6 = new Book("Atomic Habits", "James Clear", "Non-Fiction", 2018, 10);

        if (b1.getBookId() != null) { books.put(b1.getBookId(), b1); System.out.println("✓ Buku berhasil ditambahkan: " + b1.getBookId() + " - \"" + b1.getTitle() + "\" by " + b1.getAuthor()); }
        if (b2.getBookId() != null) { books.put(b2.getBookId(), b2); System.out.println("✓ Buku berhasil ditambahkan: " + b2.getBookId() + " - \"" + b2.getTitle() + "\" by " + b2.getAuthor()); }
        if (b3.getBookId() != null) { books.put(b3.getBookId(), b3); System.out.println("✓ Buku berhasil ditambahkan: " + b3.getBookId() + " - \"" + b3.getTitle() + "\" by " + b3.getAuthor()); }
        if (b4.getBookId() != null) { books.put(b4.getBookId(), b4); System.out.println("✓ Buku berhasil ditambahkan: " + b4.getBookId() + " - \"" + b4.getTitle() + "\" by " + b4.getAuthor()); }
        if (b5.getBookId() != null) { books.put(b5.getBookId(), b5); System.out.println("✓ Buku berhasil ditambahkan: " + b5.getBookId() + " - \"" + b5.getTitle() + "\" by " + b5.getAuthor()); }
        if (b6.getBookId() != null) { books.put(b6.getBookId(), b6); System.out.println("✓ Buku berhasil ditambahkan: " + b6.getBookId() + " - \"" + b6.getTitle() + "\" by " + b6.getAuthor()); }

        System.out.println("\n=== TRANSAKSI PEMINJAMAN ===");
        Transaction t1 = new Transaction(m1, b2, "01-12-2025", 14);
        if (t1.getTransactionId() != null) {
            transactions.put(t1.getTransactionId(), t1);
            System.out.println("✓ Peminjaman berhasil: " + m1.getName() + " meminjam \"" + b2.getTitle() + "\"");
            System.out.println("   Tanggal Pinjam: " + t1.getBorrowDate() + " | Jatuh Tempo: " + t1.getDueDate());
        }

        Transaction t2 = new Transaction(m2, b1, "05-12-2025", 14);
        if (t2.getTransactionId() != null) {
            transactions.put(t2.getTransactionId(), t2);
            System.out.println("✓ Peminjaman berhasil: " + m2.getName() + " meminjam \"" + b1.getTitle() + "\"");
            System.out.println("   Tanggal Pinjam: " + t2.getBorrowDate() + " | Jatuh Tempo: " + t2.getDueDate());
        }

        Transaction t3 = new Transaction(m3, b3, "10-11-2025", 14);
        if (t3.getTransactionId() != null) {
            transactions.put(t3.getTransactionId(), t3);
            System.out.println("✓ Peminjaman berhasil: " + m3.getName() + " meminjam \"" + b3.getTitle() + "\"");
            System.out.println("   Tanggal Pinjam: " + t3.getBorrowDate() + " | Jatuh Tempo: " + t3.getDueDate());
        }

        Transaction t4 = new Transaction(m4, b4, "20-11-2025", 14);
        if (t4.getTransactionId() != null) {
            transactions.put(t4.getTransactionId(), t4);
            System.out.println("✓ Peminjaman berhasil: " + m4.getName() + " meminjam \"" + b4.getTitle() + "\"");
            System.out.println("   Tanggal Pinjam: " + t4.getBorrowDate() + " | Jatuh Tempo: " + t4.getDueDate());
        }

        Transaction t5 = new Transaction(m1, b5, "01-11-2025", 30);
        if (t5.getTransactionId() != null) {
            transactions.put(t5.getTransactionId(), t5);
            System.out.println("✓ Peminjaman berhasil: " + m1.getName() + " meminjam \"" + b5.getTitle() + "\"");
            System.out.println("   Tanggal Pinjam: " + t5.getBorrowDate() + " | Jatuh Tempo: " + t5.getDueDate());
        }

        Transaction t6 = new Transaction(m2, b6, "04-12-2025", 14);
        if (t6.getTransactionId() != null) {
            transactions.put(t6.getTransactionId(), t6);
            System.out.println("✓ Peminjaman berhasil: " + m2.getName() + " meminjam \"" + b6.getTitle() + "\"");
            System.out.println("   Tanggal Pinjam: " + t6.getBorrowDate() + " | Jatuh Tempo: " + t6.getDueDate());
        }


        Transaction t8 = new Transaction(m4, b2, "10-11-2025", 14);
        if (t8.getTransactionId() != null) {
            transactions.put(t8.getTransactionId(), t8);
            System.out.println("✓ Peminjaman berhasil: " + m4.getName() + " meminjam \"" + b2.getTitle() + "\"");
            System.out.println("   Tanggal Pinjam: " + t8.getBorrowDate() + " | Jatuh Tempo: " + t8.getDueDate());
        }

        System.out.println("\n=== PENGEMBALIAN BUKU ===");

        if (t3.processReturn("04-12-2025")) {
            System.out.println("✓ " + t3.getMember().getName() + " mengembalikan \"" + t3.getBook().getTitle() + "\"");
            String feeText = t3.getLateFee() > 0 ?
                    String.format("%s (setelah diskon %s)", currencyFormat.format(t3.getLateFee()), new DecimalFormat("0.#%").format(t3.getMember().getMembershipDiscount())) :
                    currencyFormat.format(0.0);
            System.out.println(String.format("   Tanggal Kembali: %s | Terlambat: %d hari", t3.getReturnDate(), t3.getDaysLate()));
            System.out.println(String.format("   Denda: %s", feeText));
        }

        if (t4.processReturn("03-12-2025")) {
            System.out.println("✓ " + t4.getMember().getName() + " mengembalikan \"" + t4.getBook().getTitle() + "\"");
            System.out.println(String.format("   Tanggal Kembali: %s | Tepat Waktu", t4.getReturnDate()));
            System.out.println(String.format("   Denda: %s", currencyFormat.format(t4.getLateFee())));
        }


        if (t8.processReturn("15-12-2025")) {
            System.out.println("✓ " + t8.getMember().getName() + " mengembalikan \"" + t8.getBook().getTitle() + "\"");
            String feeText = t8.getLateFee() > 0 ?
                    String.format("%s (setelah diskon %s)", currencyFormat.format(t8.getLateFee()), new DecimalFormat("0.#%").format(t8.getMember().getMembershipDiscount())) :
                    currencyFormat.format(0.0);
            System.out.println(String.format("   Tanggal Kembali: %s | Terlambat: %d hari", t8.getReturnDate(), t8.getDaysLate()));
            System.out.println(String.format("   Denda: %s", feeText));
        }

        System.out.println("\n============================================");
        System.out.println("DAFTAR ANGGOTA PERPUSTAKAAN");
        System.out.println("============================================");
        for (Member m : members.values()) {
            m.displayInfo();
        }
        System.out.println("============================================");
        System.out.println("Total Anggota Terdaftar: " + Member.getTotalMembers());

        System.out.println("\n============================================");
        System.out.println("DAFTAR KOLEKSI BUKU");
        System.out.println("============================================");
        for (Book b : books.values()) {
            b.displayBookInfo();
        }
        System.out.println("============================================");
        System.out.println("Total Buku Terdaftar: " + Book.getTotalBooks());

        System.out.println("\n============================================");
        System.out.println("DAFTAR TRANSAKSI PEMINJAMAN");
        System.out.println("============================================");
        for (Transaction t : transactions.values()) {
            t.displayTransaction();
        }
        System.out.println("============================================");


        System.out.println("\n=== TEST UPGRADE MEMBERSHIP ===");
        Member memberToUpgrade = m3;
        System.out.println(String.format("  Anggota: %s (%s)", memberToUpgrade.getName(), memberToUpgrade.getMembershipType()));

        if (memberToUpgrade.upgradeMembership("Gold")) {
            System.out.println(String.format("✓ %s berhasil di-upgrade dari Silver ke Gold!", memberToUpgrade.getName()));
            System.out.println(String.format("  Batas Pinjam Baru: %d buku | Diskon Denda Baru: %s", memberToUpgrade.getMaxBorrowLimit(), new DecimalFormat("0.#%").format(memberToUpgrade.getMembershipDiscount())));
        } else {
            System.out.println("✗ Upgrade gagal.");
        }

        Member platinumMember = m1;
        System.out.println("\n  Anggota: " + platinumMember.getName() + " (" + platinumMember.getMembershipType() + ")");
        if (!platinumMember.upgradeMembership("Platinum")) {
            System.out.println("✓ Test gagal upgrade Platinum ke Platinum berhasil ditangkap.");
        }

        System.out.println("\n=== TEST VALIDASI ===");

        Member invalidEmail = new Member("Invalid Email", "test.com", "081234567890", 2020, "Silver");
        Member invalidPhone = new Member("Invalid Phone", "test@test.com", "12345", 2020, "Silver");
        Member invalidType = new Member("Invalid Type", "test@test.com", "081234567890", 2020, "Bronze");

        Book invalidYear = new Book("Old Book", "Anonim", "Fiction", 1899, 1);
        Book invalidCopies = new Book("Copies Test", "Tester", "Science", 2020, 10);
        invalidCopies.setAvailableCopies(15);

        Book singleCopyBook = new Book("Single Copy", "Solo", "Technology", 2023, 1);
        Transaction t_borrow1 = new Transaction(m1, singleCopyBook, "05-12-2025", 14);
        if (t_borrow1.getTransactionId() != null) {
            transactions.put(t_borrow1.getTransactionId(), t_borrow1);
            System.out.println("✓ Peminjaman " + singleCopyBook.getTitle() + " berhasil (1/1)");
        }

        Transaction t_borrow2 = new Transaction(m2, singleCopyBook, "05-12-2025", 14);
        if (t_borrow2.getTransactionId() == null) {
            System.out.println("✓ Error: Buku tidak tersedia untuk dipinjam (stok habis) berhasil ditangkap.");
        }

        long totalActive = transactions.values().stream().filter(t -> t.getTransactionStatus().equals("Aktif")).count();
        long totalOverdue = transactions.values().stream().filter(t -> t.getTransactionStatus().contains("Terlambat") && t.getReturnDate() == null).count();
        double totalLateFee = transactions.values().stream().mapToDouble(Transaction::getLateFee).sum();

        Map<String, Long> memberActivity = new HashMap<>();
        transactions.values().forEach(t -> {
            String memberId = t.getMember().getMemberId();
            memberActivity.put(memberId, memberActivity.getOrDefault(memberId, 0L) + 1);
        });
        String mostActiveMemberId = memberActivity.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
        String mostActiveMemberName = mostActiveMemberId != null ? members.get(mostActiveMemberId).getName() + " (" + members.get(mostActiveMemberId).getMembershipType() + ")" : "-";

        Map<String, Long> bookPopularity = new HashMap<>();
        transactions.values().forEach(t -> {
            String bookId = t.getBook().getBookId();
            bookPopularity.put(bookId, bookPopularity.getOrDefault(bookId, 0L) + 1);
        });
        String mostPopularBookId = bookPopularity.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
        Book mostPopularBook = mostPopularBookId != null ? books.get(mostPopularBookId) : null;
        String mostPopularBookInfo = mostPopularBook != null ? mostPopularBook.getTitle() + " (" + mostPopularBook.getCategory() + ")" : "-";

        Map<String, Long> categoryCount = new HashMap<>();
        transactions.values().forEach(t -> {
            String category = t.getBook().getCategory();
            categoryCount.put(category, categoryCount.getOrDefault(category, 0L) + 1);
        });
        String favoriteCategories = categoryCount.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(2)
                .map(Map.Entry::getKey)
                .reduce((c1, c2) -> c1 + " & " + c2)
                .orElse("-");


        System.out.println("\n============================================");
        System.out.println("STATISTIK SISTEM");
        System.out.println("============================================");
        System.out.println("Total Anggota Terdaftar\t\t: " + Member.getTotalMembers() + " orang");
        System.out.println("Total Buku Tersedia\t\t: " + Book.getTotalBooks() + " judul");
        System.out.println("Total Transaksi\t\t\t: " + Transaction.getTotalTransactions() + " transaksi");
        System.out.println("Transaksi Aktif\t\t\t: " + totalActive + " peminjaman");
        System.out.println("Transaksi Terlambat (Belum Kembali): " + totalOverdue + " peminjaman");
        System.out.println("Total Denda Terkumpul\t\t: " + currencyFormat.format(totalLateFee));
        System.out.println();
        System.out.println("Anggota Paling Aktif\t\t: " + mostActiveMemberName);
        System.out.println("Buku Paling Populer\t\t: " + mostPopularBookInfo);
        System.out.println("Kategori Favorit\t\t: " + favoriteCategories);
        System.out.println("============================================");


        System.out.println("\n=== DEMONSTRASI ENCAPSULATION (Getter & Setter) ===");
        System.out.println("Sebelum ubah (MBR001): " + m1.getName() + ", Email: " + m1.getEmail());
        m1.setName("Alice J. Smith");
        m1.setEmail("new.alice@update.com");
        System.out.println("Setelah ubah (MBR001): " + m1.getName() + ", Email: " + m1.getEmail());
        System.out.println("--------------------------------------------------");

        System.out.println("\n============================================");
        System.out.println("PROGRAM SELESAI");
        System.out.println("============================================");
    }
}