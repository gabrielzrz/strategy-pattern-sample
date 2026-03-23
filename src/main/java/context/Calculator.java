package context;

import strategy.MathOperation;

import java.math.BigDecimal;
import java.util.Objects;

public class Calculator {

    private MathOperation operation;

    public void setOperation(MathOperation operation) {
        this.operation = operation;
    }

    public BigDecimal calculate(BigDecimal number1, BigDecimal number2) {
        operatorValid();
        if (Objects.isNull(number1) || Objects.isNull(number2)) {
            throw new IllegalStateException("Numbers can't be null");
        }
        return operation.execute(number1, number2);
    }

    public String getCurrentOperation() {
        operatorValid();
        return operation.getOperationName();
    }

    public void operatorValid() {
        if (Objects.isNull(operation)) {
            throw new IllegalStateException("No operation has been defined!");
        }
    }
}
