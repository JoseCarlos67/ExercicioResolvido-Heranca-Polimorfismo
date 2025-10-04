package application;

import entities.Employee;
import entities.OutsourcedEmployee;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        ByteArrayInputStream fakeInput = autofillingOfData();
        System.setIn(fakeInput);

        Scanner scanner = new Scanner(System.in);

        List<Employee> listOfEmployees = new ArrayList<>();
        registerEmployee(listOfEmployees, scanner);

        displayEmployeesPay(listOfEmployees);

        scanner.close();
    }

    private static ByteArrayInputStream autofillingOfData() {
        String fakeInputString = """
                3
                n
                Alex
                50
                20.00
                y
                Bob
                100
                15.00
                200.00
                n
                Maria
                60
                20.00
                """;
        return new ByteArrayInputStream(fakeInputString.getBytes());
    }

    private static void registerEmployee(List<Employee> listOfEmployees, Scanner scanner) {
        System.out.print("Enter the number of employees: ");
        byte quantityOfEmployee = scanner.nextByte();

        for (byte i = 1; i <= quantityOfEmployee; i++) {
            System.out.println("Employee #" + i + " data:");

            System.out.print("Outsourced (y/n)? ");
            char ch = scanner.next().charAt(0);

            System.out.print("Name: ");
            scanner.nextLine();
            String name = scanner.nextLine();

            System.out.print("Hours: ");
            int hours = scanner.nextInt();

            System.out.print("Value per hour ");
            double valuePerHour = scanner.nextDouble();

            if (ch == 'y') {
                System.out.print("Additional charge: ");
                double additionalCharge = scanner.nextDouble();

                listOfEmployees.add(new OutsourcedEmployee(name, hours, valuePerHour, additionalCharge));
            } else {
                listOfEmployees.add(new Employee(name, hours, valuePerHour));
            }
        }
    }

    private static void displayEmployeesPay(List<Employee> listOfEmployees) {
        System.out.println("\n\nPAYMENTS:");

        for (Employee employee : listOfEmployees) {
            System.out.println(employee.getName() + " - $ " + String.format("%.2f", employee.payment()));
        }
    }
}
