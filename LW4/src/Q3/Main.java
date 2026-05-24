package Q3;

import java.util.Scanner;

public class Main {
    public void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter inner radius:");
        double ri = scanner.nextDouble();

        System.out.print("Enter outer radius:");
        double ro = scanner.nextDouble();

        Circle inner = new Circle(ri);
        Circle outer = new Circle(ro);

        double area = outer.computeArea()- inner.computeArea();
        System.out.println("Area of the circle:"+area);
    }
}
