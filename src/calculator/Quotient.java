package calculator;

public class Quotient extends Calculator {
    private double numerator;
    private double denominator;

    public Quotient(String name, double numerator, double denominator) {
        super(name);
        this.numerator = numerator;
        this.denominator = denominator;
    }

    public double getNumerator() {
        return numerator;
    }

    public void setNumerator(double numerator) {
        this.numerator = numerator;
    }

    public double getDenominator() {
        return denominator;
    }

    public void setDenominator(double denominator) {
        this.denominator = denominator;
    }

    @Override
    public double calculateResult() {
        return this.numerator / this.denominator;
    }

    @Override
    public boolean isRound(double value) {
        return value % 1 == 0;
    }

    @Override
    public void printResult() {
        int roundResult = (int) calculateResult();

        if (isRound(this.numerator) && isRound(this.denominator)) {
            if (isRound(calculateResult())) {
                System.out.println((int) this.numerator + " / " + (int) this.denominator + " = " + roundResult);
            } else {
                System.out.println((int) this.numerator + " / " + (int) this.denominator + " = " + calculateResult());
            }
        } else if (isRound(this.numerator)) {
            if (isRound(calculateResult())) {
                System.out.println((int) this.numerator + " / " + this.denominator + " = " + roundResult);
            } else {
                System.out.println((int) this.numerator + " / " + this.denominator + " = " + calculateResult());
            }
        } else if (isRound(this.denominator)) {
            if (isRound(calculateResult())) {
                System.out.println(this.numerator + " / " + (int) this.denominator + " = " + roundResult);
            } else {
                System.out.println(this.numerator + " / " + (int) this.denominator + " = " + calculateResult());
            }
        } else {
            if (isRound(calculateResult())) {
                System.out.println(this.numerator + " / " + this.denominator + " = " + roundResult);
            } else {
                System.out.println(this.numerator + " / " + this.denominator + " = " + calculateResult());
            }
        }

        if (this.denominator == 0) {
            System.out.println("Cannot divide by zero!");
        }
    }
}
