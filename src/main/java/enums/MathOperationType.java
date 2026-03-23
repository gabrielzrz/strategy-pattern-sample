package enums;

public enum MathOperationType {

    ADDITION("Addition"),
    SUBTRACTION("Subtraction"),
    MULTIPLICATION("Multiplication"),
    DIVISION("Division");

    private final String description;

    MathOperationType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
