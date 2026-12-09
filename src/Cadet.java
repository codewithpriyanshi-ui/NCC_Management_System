/**
 * Represents an NCC Cadet extending the abstract Person class.
 * Demonstrates Inheritance, Encapsulation, and Polymorphism (Method Overriding).
 */
public class Cadet extends Person {
    private final String regtNo;
    private String battalion;
    private String certificate;

    public Cadet(String name, String regtNo, String battalion, String certificate)
            throws InvalidCertificateException {
        this(name, "N/A", regtNo, battalion, certificate);
    }

    public Cadet(String name, String phone, String regtNo, String battalion, String certificate)
            throws InvalidCertificateException {
        super(name, phone);
        this.regtNo = validateRegtNo(regtNo);
        this.battalion = validateBattalion(battalion);
        this.certificate = validateCertificate(certificate);
    }

    private static String validateBattalion(String battalion) {
        if (battalion == null || battalion.trim().isEmpty()) {
            throw new IllegalArgumentException("Battalion cannot be empty.");
        }
        return battalion.trim().toUpperCase();
    }

    private static String validateCertificate(String certificate) throws InvalidCertificateException {
        if (certificate == null || certificate.trim().isEmpty()) {
            throw new InvalidCertificateException("Certificate cannot be empty. Allowed values: A, B, or C.");
        }
        String normalized = certificate.trim().toUpperCase();
        if (!normalized.equals("A") && !normalized.equals("B") && !normalized.equals("C")) {
            throw new InvalidCertificateException(
                "Invalid NCC certificate '" + certificate + "'. Only A, B, or C are valid."
            );
        }
        return normalized;
    }

    /**
     * Validates and normalizes an NCC registration number.
     */
    public static String validateRegtNo(String regtNo) {
        if (regtNo == null || regtNo.trim().isEmpty()) {
            throw new IllegalArgumentException("Registration number cannot be empty.");
        }
        String normalized = regtNo.trim().toUpperCase();
        if (!normalized.matches("[A-Z0-9/-]{4,20}")) {
            throw new IllegalArgumentException(
                "Invalid registration number '" + regtNo + "'. Use 4-20 alphanumeric characters (e.g., MH24SDA1001)."
            );
        }
        return normalized;
    }

    public String getRegtNo() {
        return regtNo;
    }

    public String getBattalion() {
        return battalion;
    }

    public void setBattalion(String battalion) {
        this.battalion = validateBattalion(battalion);
    }

    public String getCertificate() {
        return certificate;
    }

    public void setCertificate(String certificate) throws InvalidCertificateException {
        this.certificate = validateCertificate(certificate);
    }

    @Override
    public String getRole() {
        return "NCC Cadet (Cert " + certificate + ")";
    }

    @Override
    public void displayDetails() {
        System.out.printf(
            "Regt No: %-14s | Name: %-20s | Phone: %-10s | Battalion: %-14s | Cert: %s%n",
            regtNo, getName(), getPhone(), battalion, certificate
        );
    }

    @Override
    public String toString() {
        return regtNo + " - " + getName() + " [" + battalion + ", Cert " + certificate + "]";
    }
}
