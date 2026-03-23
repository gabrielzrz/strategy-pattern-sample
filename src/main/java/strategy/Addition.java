package strategy;

import enums.MathOperationType;

import java.math.BigDecimal;

public class Addition implements MathOperation {

    @Override
    public BigDecimal execute(BigDecimal number1, BigDecimal number2) {
        return number1.add(number2);
    }

    @Override
    public String getOperationName() {
        return MathOperationType.ADDITION.getDescription();
    }
}
