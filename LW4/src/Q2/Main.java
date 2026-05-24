package Q2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter temp in fahrenheit:");
        double f = scanner.nextDouble();

        Temperature temp = new Temperature();
        temp.setFahrenheit(f);
        System.out.println("Temp in celsius:"+temp.toCelsius());
    }
}
