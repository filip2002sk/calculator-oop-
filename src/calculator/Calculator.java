package calculator;

public abstract class Calculator {
    protected String name;

    public Calculator(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract double calculateResult();

    public abstract boolean isRound(double value);

    public abstract void printResult();
}
