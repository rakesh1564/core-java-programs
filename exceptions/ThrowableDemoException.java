package exceptions;

public class ThrowableDemoException extends Throwable {
    public ThrowableDemoException() {
        super();
    }
    public ThrowableDemoException(String message) {
        super(message);
    }
    public ThrowableDemoException(String message, Throwable cause) {
        super(message, cause);
    }
    
}
