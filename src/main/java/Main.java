import context.Calculator;
import strategy.Addition;
import strategy.Division;
import strategy.Multiplication;
import strategy.Subtraction;

void main() {
    IO.println("Hello, World!");

    Calculator calculator = new Calculator();
    BigDecimal number1 = new BigDecimal("10");
    BigDecimal number2 = new BigDecimal("5");

    calculator.setOperation(new Addition());
    displayResult(calculator, number1, number2);

    calculator.setOperation(new Subtraction());
    displayResult(calculator, number1, number2);

    calculator.setOperation(new Multiplication());
    displayResult(calculator, number1, number2);

    calculator.setOperation(new Division());
    displayResult(calculator, number1, number2);

    try {
        // Division By zero
        calculator.setOperation(new Division());
        BigDecimal result = calculator.calculate(number1, BigDecimal.ZERO);
        IO.println("Result: %s".formatted(result));
    } catch (ArithmeticException e) {
        IO.println(e);
    }
}

private void displayResult(Calculator calc, BigDecimal n1, BigDecimal n2) {
    BigDecimal result = calc.calculate(n1, n2);
    IO.println("%s: %s and %s = %s".formatted(
            calc.getCurrentOperation(), n1, n2, result
    ));
}
