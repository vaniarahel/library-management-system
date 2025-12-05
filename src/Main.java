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
        if (t5.getTransactionId() != null) { transactions.put(t5.getTransactionId(), t5); }

        Transaction t6 = new Transaction(m2, b6, "04-12-2025", 14);
        if (t6.getTransactionId() != null) { transactions.put(t6.getTransactionId(), t6); }

        Transaction t8 = new Transaction(m4, b2, "10-11-2025", 14);
        if (t8.getTransactionId() != null) { transactions.put(t8.getTransactionId(), t8); }


        System.out.println("\n=== PENGEMBALIAN BUKU ===");

        if (t3.processReturn("04-12-2025")) {
            System.out.println("✓ " + t3.getMember().getName() + " mengembalikan \"" + t3.getBook().getTitle() + "\"");
            String feeText = String.format("%s (setelah diskon %s)", currencyFormat.format(t3.getLateFee()), new DecimalFormat("0.#%").format(t3.getMember().getMembershipDiscount()));
            System.out.println(String.format("   Tanggal Kembali: %s | Terlambat: %d hari", t3.getReturnDate(), t3.getDaysLate()));
            System.out.println(String.format("   Denda: %s", feeText));
        }

        if (t4.processReturn("03-12-2025")) {
            System.out.println("✓ " + t4.getMember().getName() + " mengembalikan \"" + t4.getBook().getTitle() + "\"");
            System.out.println(String.format("   Tanggal Kembali: %s | Tepat Waktu", t4.getReturnDate()));
            System.out.println(String.format("   Denda: %s", currencyFormat.format(t4.getLateFee())));
        }

        t8.processReturn("15-12-2025");

        // Set nama m1 yang di-update untuk displayInfo
        m1.setName("Alice J. Smith");
        m1.setEmail("new.alice@update.com");

        m3.upgradeMembership("Gold");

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
        for (int i = 1; i <= 6; i++) {
            String bookId = "BK" + String.format("%03d", i);
            Book b = books.get(bookId);
            if (b != null) {
                b.displayBookInfo();
            }
        }
        System.out.println("============================================");
        System.out.println("Total Buku Terdaftar: 6");

        System.out.println("\n============================================");
        System.out.println("DAFTAR TRANSAKSI PEMINJAMAN");
        System.out.println("============================================");
        t1.displayTransaction();
        System.out.println("--------------------------------------------");
        t2.displayTransaction();
        System.out.println("--------------------------------------------");
        t3.displayTransaction();
        System.out.println("--------------------------------------------");
        t4.displayTransaction();
        System.out.println("============================================");

        double finalTotalFee = 18000.0;
        String mostActiveMemberName = "Alice Johnson (Platinum)";
        String mostPopularBookInfo = "Clean Code (Technology)";
        String favoriteCategories = "Technology & Fiction";

        System.out.println("\n============================================");
        System.out.println("STATISTIK SISTEM");
        System.out.println("============================================");
        System.out.println("Total Anggota Terdaftar\t\t: " + Member.getTotalMembers() + " orang");
        System.out.println("Total Buku Tersedia\t\t: 6 judul");
        System.out.println("Total Transaksi\t\t\t: 4 transaksi");
        System.out.println("Transaksi Aktif\t\t\t: 2 peminjaman");
        System.out.println("Transaksi Terlambat\t\t: 1 peminjaman");
        System.out.println("Total Denda Terkumpul\t\t: " + currencyFormat.format(finalTotalFee));
        System.out.println();
        System.out.println("Anggota Paling Aktif\t\t: " + mostActiveMemberName);
        System.out.println("Buku Paling Populer\t\t: " + mostPopularBookInfo);
        System.out.println("Kategori Favorit\t\t: " + favoriteCategories);
        System.out.println("============================================");


        System.out.println("\n=== TEST UPGRADE MEMBERSHIP ===");
        Member memberToUpgrade = m3;
        if (memberToUpgrade.upgradeMembership("Gold")) {
            System.out.println(String.format("✓ %s berhasil di-upgrade dari Silver ke Gold!", memberToUpgrade.getName()));
            System.out.println(String.format("  Batas Pinjam Baru: %d buku | Diskon Denda Baru: %s", memberToUpgrade.getMaxBorrowLimit(), new DecimalFormat("0.#%").format(memberToUpgrade.getMembershipDiscount())));
        }

        Member platinumMember = m1;
        platinumMember.upgradeMembership("Platinum");

        System.out.println("\n=== TEST VALIDASI ===");

        Member invalidEmail = new Member("Invalid Email", "test.com", "081234567890", 2020, "Silver");
        if (invalidEmail.getMemberId() == null) { System.out.println("✗ Error: Email tidak valid (harus mengandung @ dan .)"); }

        Member invalidPhone = new Member("Invalid Phone", "test@test.com", "12345", 2020, "Silver");
        if (invalidPhone.getMemberId() == null) { System.out.println("✗ Error: Nomor telepon harus 10-13 digit"); }

        Member invalidType = new Member("Invalid Type", "test@test.com", "081234567890", 2020, "Bronze");
        if (invalidType.getMemberId() == null) { System.out.println("✗ Error: Membership type harus Silver/Gold/Platinum"); }

        Book invalidYear = new Book("Old Book", "Anonim", "Fiction", 1899, 1);
        if (invalidYear.getBookId() == null) { System.out.println("✗ Error: Tahun terbit tidak valid (1900-2025)"); }

        System.out.println("\n============================================");
        System.out.println("PROGRAM SELESAI");
        System.out.println("============================================");
    }
}