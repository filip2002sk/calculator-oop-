package calculator;

public class Exponentiation extends Calculator {
    private double cardinalNumber;
    private double exponent;

    public Exponentiation(String name, double cardinalNumber, double exponent) {
        super(name);
        this.cardinalNumber = cardinalNumber;
        this.exponent = exponent;
    }

    public double getCardinalNumber() {
        return cardinalNumber;
    }

    public void setCardinalNumber(double cardinalNumber) {
        this.cardinalNumber = cardinalNumber;
    }

    public double getExponent() {
        return exponent;
    }

    public void setExponent(double exponent) {
        this.exponent = exponent;
    }

    @Override
    public double calculateResult() {
        return Math.pow(this.cardinalNumber, this.exponent);
    }

    @Override
    public boolean isRound(double value) {
        return value % 1 == 0;
    }

    @Override
    public void printResult() {
        int roundResult = (int) calculateResult();

        if (isRound(this.cardinalNumber) && isRound(this.exponent)) {
            if (isRound(calculateResult())) {
                System.out.println((int) this.cardinalNumber + " ^ " + (int) this.exponent + " = " + roundResult);
            } else {
                System.out.println((int) this.cardinalNumber + " ^ " + (int) this.exponent + " = " + calculateResult());
            }
        } else if (isRound(this.cardinalNumber)) {
            if (isRound(calculateResult())) {
                System.out.println((int) this.cardinalNumber + " ^ " + this.exponent + " = " + roundResult);
            } else {
                System.out.println((int) this.cardinalNumber + " ^ " + this.exponent + " = " + calculateResult());
            }
        } else if (isRound(this.exponent)) {
            if (isRound(calculateResult())) {
                System.out.println(this.cardinalNumber + " ^ " + (int) this.exponent + " = " + roundResult);
            } else {
                System.out.println(this.cardinalNumber + " ^ " + (int) this.exponent + " = " + calculateResult());
            }
        } else {
            if (isRound(calculateResult())) {
                System.out.println(this.cardinalNumber + " ^ " + this.exponent + " = " + roundResult);
            } else {
                System.out.println(this.cardinalNumber + " ^ " + this.exponent + " = " + calculateResult());
            }
        }

        if (this.exponent == 0) {
            System.out.println("x ^ 0 = 1 (x represents any number)");
        }
    }
}
