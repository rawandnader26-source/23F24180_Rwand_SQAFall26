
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

        // Validate appointment time
        if (!appointment.matches("([01][0-9]|2[0-3]):[0-5][0-9]")) {
            System.out.println("Invalid appointment time.");
            input.close();
            return;
        }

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
