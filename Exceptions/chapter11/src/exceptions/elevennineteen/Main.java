package exceptions.elevennineteen;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the name and serial number: ");
            String name = sc.nextLine();
            String serialNumber = sc.nextLine();

            Phone phone= new Phone(name, serialNumber);

            phone.setName(name);
            phone.setSerialNumber(serialNumber);

            System.out.println("phone registered successfully");
            System.out.println("Name: " + phone.getName());
            System.out.println("Serial Number: " + phone.getSerialNumber());

        } catch (ValidationException e) {
            System.out.println(e.getMessage());
        }
    }
}
