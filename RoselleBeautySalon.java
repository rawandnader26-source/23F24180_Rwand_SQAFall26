
package rosellebeautysalon;

import java.util.Scanner;

public class RoselleBeautySalon {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] bookedSlots = {"10:00", "14:00", "16:00"};
        boolean isBooked = false;

        System.out.println("Welcome to Roselle Beauty Salon");
        System.out.print("Enter appointment time (HH:mm): ");

        String appointment = input.nextLine();

        for (int i = 0; i < bookedSlots.length; i++) {
            if (appointment.equals(bookedSlots[i])) {
                isBooked = true;
                break;
            }
        }

        if (isBooked) {
            System.out.println("Appointment is already booked.");
        } else {
            System.out.println("Appointment is available.");
        }

        input.close();
    }
}
