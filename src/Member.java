import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;

public class Member {
    private String memberId;
    private String name;
    private String email;
    private String phoneNumber;
    private int registrationYear;
    private String membershipType; // Silver/Gold/Platinum


    private static int totalMembers = 0;
    private static final int CURRENT_YEAR = 2025;

    public Member() {
        totalMembers++;
        this.memberId = String.format("MBR%03d", totalMembers);
    }

    public Member(String name, String email, String phoneNumber, int registrationYear, String membershipType) {
        this();
        if (! (setName(name) && setEmail(email) && setPhoneNumber(phoneNumber) && setRegistrationYear(registrationYear) && setMembershipType(membershipType))) {
            totalMembers--;
            this.memberId = null;
        }
    }


    public String getMemberId() {
        return memberId;
    }


    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public int getRegistrationYear() {
        return registrationYear;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public static int getTotalMembers() {
        return totalMembers;
    }

    private boolean isValidName(String name) { return name != null && !name.trim().isEmpty(); }
    private boolean isValidEmail(String email) { return email != null && email.contains("@") && email.contains("."); }
    private boolean isValidPhoneNumber(String phoneNumber) { return phoneNumber != null && phoneNumber.matches("\\d{10,13}"); }
    private boolean isValidRegistrationYear(int year) { return year >= 2015 && year <= CURRENT_YEAR; }
    private boolean isValidMembershipType(String type) { return type != null && (type.equalsIgnoreCase("Silver") || type.equalsIgnoreCase("Gold") || type.equalsIgnoreCase("Platinum")); }

    public boolean setName(String name) {
        if (isValidName(name)) {
            this.name = name;
            return true;
        }
        return false;
    }
    public boolean setEmail(String email) {
        if (isValidEmail(email)) {
            this.email = email;
            return true;
        }
        return false;
    }
    public boolean setPhoneNumber(String phoneNumber) {
        if (isValidPhoneNumber(phoneNumber)) {
            this.phoneNumber = phoneNumber;
            return true;
        }
        return false;
    }
    public boolean setRegistrationYear(int registrationYear) {
        if (isValidRegistrationYear(registrationYear)) {
            this.registrationYear = registrationYear;
            return true;
        }
        return false;
    }
    public boolean setMembershipType(String membershipType) {
        if (isValidMembershipType(membershipType)) {
            this.membershipType = membershipType;
            return true;
        }
        return false;
    }

    public void displayInfo() {
        if (memberId == null) return;
        DecimalFormat df = new DecimalFormat("0.#%");
        String stars = "";
        if (membershipType.equalsIgnoreCase("Platinum")) stars = "⭐⭐⭐";
        else if (membershipType.equalsIgnoreCase("Gold")) stars = "⭐⭐";
        else if (membershipType.equalsIgnoreCase("Silver")) stars = "⭐";

        System.out.println("--------------------------------------------");
        System.out.println(String.format("[%s] %s", memberId, name));
        System.out.println(String.format("Email\t\t: %s", email));
        System.out.println(String.format("Phone\t\t: %s", phoneNumber));
        System.out.println(String.format("Membership\t: %s %s", membershipType, stars));
        System.out.println(String.format("Tahun Daftar\t: %d", registrationYear));
        System.out.println(String.format("Durasi Member\t: %d tahun", getMembershipDuration()));
        System.out.println(String.format("Batas Pinjam\t: %d buku", getMaxBorrowLimit()));
        System.out.println(String.format("Diskon Denda\t:%s", df.format(getMembershipDiscount())));
    }

    public boolean upgradeMembership(String newType){
        if (memberId == null) return false;
        if (!isValidMembershipType(newType)) return false;

        String currentType = this.membershipType.toLowerCase();
        String newTypeLower = newType.toLowerCase();

        if (currentType.equals("platinum")) {
            System.err.println("✗ Error: Membership sudah Platinum (tertinggi).");
            return false;
        } else if (currentType.equals("gold") && newTypeLower.equals("platinum")) {
            this.membershipType = "Platinum";
            return true;
        } else if (currentType.equals("silver") && (newTypeLower.equals("gold") || newTypeLower.equals("platinum"))) {
            this.membershipType = newType;
            return true;
        } else {
            System.err.println(String.format("✗ Error: Upgrade dari %s ke %s tidak valid.", this.membershipType, newType));
            return false;
        }
    }

    public int getMaxBorrowLimit() {
        switch (membershipType.toLowerCase()) {
            case "platinum": return 10;
            case "gold": return 7;
            case "silver": return 5;
            default: return 0;
        }
    }

    public double getMembershipDiscount() {
        switch (membershipType.toLowerCase()) {
            case "platinum": return 0.50;
            case "gold": return 0.30;
            case "silver": return 0.10;
            default: return 0.0;
        }
    }

    public int getMembershipDuration() {
        return CURRENT_YEAR - registrationYear;
    }
}