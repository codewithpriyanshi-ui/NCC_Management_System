/**
 * Custom checked exception thrown when an NCC certificate value
 * is not one of the valid categories: A, B, or C.
 */
public class InvalidCertificateException extends Exception {
    private static final long serialVersionUID = 1L;

    public InvalidCertificateException(String message) {
        super(message);
    }
}
