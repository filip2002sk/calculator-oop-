package calculator;

import java.util.List;

public class Calculations {
    public static void main(String[] args) {
        Sum sum = new Sum("Sum of two numbers", 2.5, 2.5);
        Difference difference = new Difference("Difference of two numbers", 9.6, 6.9);
        Product product = new Product("Product of two numbers", 5.0, 4.5);
        Quotient quotient = new Quotient("Quotient of two numbers", 24.0, 6.0);
        Exponentiation exponentiation = new Exponentiation("Exponentiation", 2.0, -2.0);

        List<Calculator> calculators = List.of(sum, difference, product, quotient, exponentiation);

        for (Calculator calculate : calculators) {
            if (calculate instanceof Calculator) {
                Calculator calculateNumbers = (Calculator) calculate;
                System.out.print(calculate.getName() + ": ");
                calculateNumbers.printResult();
            }
        }

        System.out.println("------------------------------------------------------------------------------------------");

        Sum sum1 = new Sum("Sum of two whole numbers", 2.0, 2.0);
        Sum sum2 = new Sum("Sum of one whole and one decimal number", 2.0, 2.5);
        Sum sum3 = new Sum("Sum of one whole and one decimal number", 4.2, 3.0);
        Sum sum4 = new Sum("Sum of two decimal numbers", 2.4, 2.6);
        Sum sum5 = new Sum("Sum of two decimal numbers", 3.2, 2.4);

        List<Calculator> sumCalculators = List.of(sum1, sum2, sum3, sum4, sum5);

        for (Calculator calculateSum : sumCalculators) {
            if (calculateSum instanceof Calculator) {
                Calculator calculateNumbers = (Calculator) calculateSum;
                System.out.print(calculateSum.getName() + ": ");
                calculateNumbers.printResult();
            }
        }

        System.out.println("------------------------------------------------------------------------------------------");

        Difference difference1 = new Difference("Difference of two whole numbers", 6.0, 4.0);
        Difference difference2 = new Difference("Difference of one whole and one decimal number", 6.0, 2.5);
        Difference difference3 = new Difference("Difference of one whole and one decimal number", 4.5, 2.0);
        Difference difference4 = new Difference("Difference of two decimal numbers", 6.2, 4.2);
        Difference difference5 = new Difference("Difference of two decimal numbers", 4.8, 2.4);

        List<Calculator> differenceCalculators = List.of(difference1, difference2, difference3, difference4, difference5);

        for (Calculator calculateDifference : differenceCalculators) {
            if (calculateDifference instanceof Calculator) {
                Calculator calculateNumbers = (Calculator) calculateDifference;
                System.out.print(calculateDifference.getName() + ": ");
                calculateNumbers.printResult();
            }
        }

        System.out.println("------------------------------------------------------------------------------------------");

        Product product1 = new Product("Product of two whole numbers", 2.0, -3.0);
        Product product2 = new Product("Product of one whole and one decimal number", 2.0, 3.5);
        Product product3 = new Product("Product of one whole and one decimal number", 2.5, 3.0);
        Product product4 = new Product("Product of two decimal numbers", 2.5, 2.5);

        List<Calculator> productCalculators = List.of(product1, product2, product3, product4);

        for (Calculator calculateProduct : productCalculators) {
            if (calculateProduct instanceof Calculator) {
                Calculator calculateNumbers = (Calculator) calculateProduct;
                System.out.print(calculateProduct.getName() + ": ");
                calculateNumbers.printResult();
            }
        }

        System.out.println("------------------------------------------------------------------------------------------");

        Quotient quotient1 = new Quotient("Quotient of two whole numbers", 8.0, -4.0);
        Quotient quotient2 = new Quotient("Quotient of one whole and one decimal number", 9.0, 3.5);
        Quotient quotient3 = new Quotient("Quotient of one whole and one decimal number", 6.5, 3.0);
        Quotient quotient4 = new Quotient("Quotient of two decimal numbers", 4.5, 2.5);

        List<Calculator> quotientCalculators = List.of(quotient1, quotient2, quotient3, quotient4);

        for (Calculator calculateQuotient : quotientCalculators) {
            if (calculateQuotient instanceof Calculator) {
                Calculator calculateNumbers = (Calculator) calculateQuotient;
                System.out.print(calculateQuotient.getName() + ": ");
                calculateNumbers.printResult();
            }
        }

        System.out.println("------------------------------------------------------------------------------------------");

        Exponentiation exponentiation1 = new Exponentiation("Exponentiation of two whole numbers", 3.0, 2.0);
        Exponentiation exponentiation2 = new Exponentiation("Exponentiation of one whole and one decimal number", 2.0, 2.5);
        Exponentiation exponentiation3 = new Exponentiation("Exponentiation of one whole and one decimal number", 2.6, 2.0);
        Exponentiation exponentiation4 = new Exponentiation("Exponentiation of two decimal numbers", 2.2, 3.3);

        List<Calculator> exponentiationCalculators = List.of(exponentiation1, exponentiation2, exponentiation3, exponentiation4);

        for (Calculator calculateExponentiation : exponentiationCalculators) {
            if (calculateExponentiation instanceof Calculator) {
                Calculator calculateNumbers = (Calculator) calculateExponentiation;
                System.out.print(calculateExponentiation.getName() + ": ");
                calculateNumbers.printResult();
            }
        }
    }
}
