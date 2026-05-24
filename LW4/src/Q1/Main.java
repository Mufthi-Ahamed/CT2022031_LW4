package Q1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter temperature in celsius:");
        double c = scanner.nextDouble();

        Temperature temp = new Temperature(c);
        System.out.println("Temperature in Fahrenheit:"+temp.toFahreinheit());
    }
}
