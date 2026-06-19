package exception;

/**
 * IMPLEMENTASI EXCEPTION HANDLING CUSTOM
 * Kategori: Checked Exception untuk menangkap kesalahan input kasir atau database.
 */
public class CustomException extends Exception {
    
    public CustomException(String message) {
        super(message);
    }

    public CustomException(String message, Throwable cause) {
        super(message, cause);
    }
}
