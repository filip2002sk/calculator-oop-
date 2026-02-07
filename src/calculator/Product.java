package calculator;

public class Product extends Calculator {
    private double number1;
    private double number2;

    public Product(String name, double number1, double number2) {
        super(name);
        this.number1 = number1;
        this.number2 = number2;
    }

    public double getNumber1() {
        return number1;
    }

    public void setNumber1(double number1) {
        this.number1 = number1;
    }

    public double getNumber2() {
        return number2;
    }

    public void setNumber2(double number2) {
        this.number2 = number2;
    }

    @Override
    public double calculateResult() {
        return this.number1 * this.number2;
    }

    @Override
    public boolean isRound(double value) {
        return value % 1 == 0;
    }

    @Override
    public void printResult() {
        int roundResult = (int) calculateResult();

        if (isRound(this.number1) && isRound(this.number2)) {
            System.out.println((int) this.number1 + " * " + (int) this.number2 + " = " + roundResult);
        } else if (isRound(this.number1)) {
            if (isRound(calculateResult())) {
                System.out.println((int) this.number1 + " * " + this.number2 + " = " + roundResult);
            } else {
                System.out.println((int) this.number1 + " * " + this.number2 + " = " + calculateResult());
            }
        } else if (isRound(this.number2)) {
            if (isRound(calculateResult())) {
                System.out.println(this.number1 + " * " + (int) this.number2 + " = " + roundResult);
            } else {
                System.out.println(this.number1 + " * " + (int) this.number2 + " = " + calculateResult());
            }
        } else {
            if (isRound(calculateResult())) {
                System.out.println(this.number1 + " * " + this.number2 + " = " + roundResult);
            } else {
                System.out.println(this.number1 + " * " + this.number2 + " = " + calculateResult());
            }
        }
    }
}
