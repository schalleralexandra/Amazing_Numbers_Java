package numbers.util;

public class ValidationResult {
    private final boolean valid;
    private final String message;
    private final String type;

    public ValidationResult(boolean valid, String message, String type) {
        this.valid = valid;
        this.message = message;
        this.type = type;
    }
    public boolean isValid() {
        return valid;
    }

    public String getMessage() {
        return message;
    }

    public String getType() {
        return type;
    }
}
