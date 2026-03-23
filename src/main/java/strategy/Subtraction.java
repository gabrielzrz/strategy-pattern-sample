package strategy;

import enums.MathOperationType;

import java.math.BigDecimal;

public class Subtraction implements MathOperation {

    @Override
    public BigDecimal execute(BigDecimal number1, BigDecimal number2) {
        return number1.subtract(number2);
    }

    @Override
    public String getOperationName() {
        return MathOperationType.SUBTRACTION.getDescription();
    }
}
