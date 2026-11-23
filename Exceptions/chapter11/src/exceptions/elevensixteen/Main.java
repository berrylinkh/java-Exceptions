package exceptions.elevensixteen;

public class Main {
    public static void main(String[] args) {
        double firstNumber = 12;
        double secondNumber = 0;
        String sign = "%";
        try {
            if (sign.equals("+")) {
                System.out.print(firstNumber + secondNumber);
            } else if (sign.equals("-")) {
                System.out.print(firstNumber - secondNumber);
            } else if (sign.equals("*")) {
                System.out.print(firstNumber * secondNumber);
            } else if (sign.equals("/")) {
                if (secondNumber == 0) {
                    throw new ExceptionC("Second number cannot be zero");
                }
                System.out.print(firstNumber / secondNumber);
            } else {
                throw new ExceptionB("Invalid math Sign");
            }
        } catch (ExceptionA e) {
            System.out.println(e.getMessage());
        }
    }
}
