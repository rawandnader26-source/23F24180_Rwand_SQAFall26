package rosellebeautysalon;

import java.util.Scanner;

public class ServicePriceCalculation {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double total = 0;

        System.out.println("Welcome to Roselle Beauty Salon");

        System.out.print("Haircut (5 OMR) - yes/no: ");
        if (input.nextLine().equalsIgnoreCase("yes")) {
            total += 5;
        }

        System.out.print("Makeup (10 OMR) - yes/no: ");
        if (input.nextLine().equalsIgnoreCase("yes")) {
            total += 10;
        }

        System.out.print("Manicure (3 OMR) - yes/no: ");
        if (input.nextLine().equalsIgnoreCase("yes")) {
            total += 3;
        }

        System.out.println("Total price: " + total + " OMR");

        input.close();
    }
}
