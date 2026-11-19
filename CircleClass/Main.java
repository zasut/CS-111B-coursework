package CircleClass;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);

        System.out.println("\n***** This program will calculate the area of two circles and then determine if they overlap. *****\n");

        System.out.print("To begin, enter the x-coordinate of the first circle: ");
        double x1 = scnr.nextDouble();
        System.out.print("Enter the y-coordinate of the first circle: ");
        double y1 = scnr.nextDouble();
        System.out.print("Enter the radius of the first circle: ");
        double r1 = scnr.nextDouble();

        System.out.print("Now enter the x-coordinate of the second circle: ");
        double x2 = scnr.nextDouble();
        System.out.print("Enter the y-coordinate of the second circle: ");
        double y2 = scnr.nextDouble();
        System.out.print("Enter the radius of the second circle: ");
        double r2 = scnr.nextDouble();

        Circle c1 = new Circle(x1, y1, r1);
        Circle c2 = new Circle(x2, y2, r2);

        System.out.printf("Circle 1 area: %.2f%n", c1.getArea());
        System.out.printf("Circle 2 area: %.2f%n", c2.getArea());
        System.out.println("Do the circles overlap? " + c1.doesOverlap(c2));

        scnr.close();
    }
}