package strategy;

import enums.MathOperationType;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Division implements MathOperation {

    private static final int SCALE = 2;

    @Override
    public BigDecimal execute(BigDecimal number1, BigDecimal number2) {
        if (number2.compareTo(BigDecimal.ZERO) == 0) {
            throw new ArithmeticException("Error: Division by zero is not allowed!");
        }
        return number1.divide(number2, SCALE, RoundingMode.HALF_UP);
    }

    @Override
    public String getOperationName() {
        return MathOperationType.DIVISION.getDescription();
    }
}
