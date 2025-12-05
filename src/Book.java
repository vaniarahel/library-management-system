import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;

public class Book {
    private String bookId;
    private String title;
    private String author;
    private String category;
    private int publicationYear;
    private boolean isAvailable;
    private int totalCopies;
    private int availableCopies;

    public static int totalBooks = 0; // Inisialisasi 0

    // Variabel statis yang hilang (diambil dari spesifikasi sebelumnya)
    private static final int CURRENT_YEAR = 2025;
    private static final String[] VALID_CATEGORIES = {"Fiction", "Non-Fiction", "Science", "Technology", "History"};

    public Book(){
        totalBooks++;
        this.bookId = String.format("BK%03d", totalBooks);
        this.isAvailable = true;
    }

    public Book(String title, String author, String category, int publicationYear, int totalCopies) {
        this();

        if (setTitle(title) && setAuthor(author) && setCategory(category) && setPublicationYear(publicationYear) && setTotalCopies(totalCopies) && setAvailableCopies(totalCopies)) {
        } else {
            totalBooks--;
            this.bookId = null;
        }
    }

    private boolean isValidTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            System.err.println("✗ Error: Judul buku tidak boleh kosong.");
            return false;
        }
        return true;
    }

    private boolean isValidAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            System.err.println("✗ Error: Nama penulis tidak boleh kosong.");
            return false;
        }
        return true;
    }

    private boolean isValidCategory(String category) {
        if (category == null) {
            System.err.println("✗ Error: Kategori tidak boleh kosong.");
            return false;
        }
        for (String validCategory : VALID_CATEGORIES) {
            if (validCategory.equalsIgnoreCase(category)) {
                return true;
            }
        }
        System.err.println("✗ Error: Kategori harus salah satu dari: Fiction/Non-Fiction/Science/Technology/History.");
        return false;
    }

    private boolean isValidPublicationYear(int year) {
        if (year < 1900 || year > CURRENT_YEAR) {
            System.err.println("✗ Error: Tahun terbit tidak valid (1900-" + CURRENT_YEAR + ")");
            return false;
        }
        return true;
    }

    private boolean isValidCopies(int copies) {
        if (copies < 0) {
            System.err.println("✗ Error: Jumlah kopi tidak boleh negatif.");
            return false;
        }
        return true;
    }

    public void displayBookInfo() {
        if (bookId == null) return;
        String status = getAvailabilityStatus();
        String newRelease = isNewRelease() ? " [NEW RELEASE]" : "";
        String emoji = "";
        if (status.contains("Banyak")) emoji = "✓";
        else if (status.contains("Terbatas")) emoji = "⚠️";
        else if (status.contains("Tidak")) emoji = "✗";

        System.out.println("--------------------------------------------");
        System.out.println(String.format("[%s] %s", bookId, title));
        System.out.println(String.format("Penulis\t\t: %s", author));
        System.out.println(String.format("Kategori\t: %s", category));
        System.out.println(String.format("Tahun Terbit\t: %d", publicationYear));
        System.out.println(String.format("Umur Buku\t: %d tahun", getBookAge()));
        System.out.println(String.format("Total Copy\t: %d eksemplar", totalCopies));
        System.out.println(String.format("Tersedia\t: %d eksemplar | Status: %s %s%s", availableCopies, status, emoji, newRelease));
    }

    public boolean borrowBook() {
        if (bookId == null) return false;
        if (availableCopies > 0) {
            availableCopies--;
            if (availableCopies == 0) {
                isAvailable = false;
            }
            return true;
        } else {
            isAvailable = false;
            System.err.println("✗ Error: Buku " + title + " tidak tersedia untuk dipinjam.");
            return false;
        }
    }

    public void returnBook() {
        if (bookId == null) return;
        if (availableCopies < totalCopies) {
            availableCopies++;
            isAvailable = true;
        }
    }

    public int getBookAge() {
        if (publicationYear == 0) return 0;
        return CURRENT_YEAR - publicationYear;
    }

    public boolean isNewRelease() {
        return getBookAge() <= 2;
    }

    public String getAvailabilityStatus() {
        if (availableCopies > 5) {
            return "Banyak Tersedia";
        } else if (availableCopies >= 1 && availableCopies <= 5) {
            return "Terbatas";
        } else {
            return "Tidak Tersedia";
        }
    }

    public static int getTotalBooks() {
        return totalBooks;
    }

    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public int getPublicationYear() { return publicationYear; }
    public boolean isAvailable() { return isAvailable; }
    public int getTotalCopies() { return totalCopies; }
    public int getAvailableCopies() { return availableCopies; }

    public boolean setTitle(String title) {
        if (isValidTitle(title)) {
            this.title = title;
            return true;
        }
        return false;
    }

    public boolean setAuthor(String author) {
        if (isValidAuthor(author)) {
            this.author = author;
            return true;
        }
        return false;
    }

    public boolean setCategory(String category) {
        if (isValidCategory(category)) {
            this.category = category;
            return true;
        }
        return false;
    }

    public boolean setPublicationYear(int publicationYear) {
        if (isValidPublicationYear(publicationYear)) {
            this.publicationYear = publicationYear;
            return true;
        }
        return false;
    }

    public boolean setTotalCopies(int totalCopies) {
        if (isValidCopies(totalCopies)) {
            this.totalCopies = totalCopies;
            if (this.availableCopies > totalCopies) {
                this.availableCopies = totalCopies;
            }
            return true;
        }
        return false;
    }

    public boolean setAvailableCopies(int availableCopies) {
        if (isValidCopies(availableCopies)) {
            if (availableCopies > this.totalCopies) {
                System.err.println("✗ Error: availableCopies tidak boleh > totalCopies.");
                return false;
            }
            this.availableCopies = availableCopies;
            this.isAvailable = availableCopies > 0;
            return true;
        }
        return false;
    }
}