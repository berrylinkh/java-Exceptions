
package exceptions.usingclassexception;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        double firstNumber = 12;
        double secondNumber = 0;
        double thirdNumber = -12;
        String sign = "/";
        String secondSign = "+";

        try {
            if (sign.equals("/")) {
                if (secondNumber == 0) {
                    throw new ExceptionA(
                            "Your second number cannot be zero"
                    );
                }
                System.out.print(firstNumber / secondNumber);
            }

        } catch (Exception exception) {
            System.out.println(exception.getMessage());
        }
        try {
            if (secondSign.equals("+")) {
                if (thirdNumber < 0) {
                    throw new ExceptionB(
                            "Your third number cannot be negative"
                    );
                }
                System.out.print(firstNumber + secondNumber);
            }

        } catch (Exception exception) {
            System.out.println(exception.getMessage());
        }
        try {
            String name = null;
            System.out.println(name.length());

        } catch (Exception exception) {
            System.out.println(exception);
        }

        try {
            throw new IOException("IOException occurred");

        } catch (Exception exception) {
            System.out.println(exception.getMessage());
        }
    }
}
