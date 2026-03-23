package strategy;

import java.math.BigDecimal;

public interface MathOperation {
    BigDecimal execute(BigDecimal number1, BigDecimal number2);
    String getOperationName();
}
