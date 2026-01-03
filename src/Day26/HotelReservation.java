package Day26;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class HotelReservation {

    public static void main(String[] args) {

        System.out.println("Welcome to Hotel Reservation Program");

        HotelReservationSystem system = new HotelReservationSystem();

        // UC-2, UC-4, UC-7
        system.addHotel(new Hotel(
                "Lakewood", 3,
                110, 90,
                80, 80));

        system.addHotel(new Hotel(
                "Bridgewood", 4,
                160, 60,
                110, 50));

        system.addHotel(new Hotel(
                "Ridgewood", 5,
                220, 150,
                100, 40));

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Customer Type (Regular/Rewards): ");
            String customerType = sc.next();

            sc.nextLine();
            System.out.print("Enter Dates (ddMMMyyyy, comma separated): ");
            String inputDates = sc.nextLine();

            List<LocalDate> dates = parseDates(inputDates);

            Hotel cheapestHotel =
                    system.findCheapestBestRatedHotel(customerType, dates);

            int totalRate =
                    system.calculateTotal(
                            cheapestHotel,
                            dates,
                            CustomerType.valueOf(customerType.toUpperCase()));

            System.out.println(
                    cheapestHotel.getName()
                            + ", Rating: " + cheapestHotel.getRating()
                            + " and Total Rates: $" + totalRate);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // UC-10 Regex + Date validation
    private static List<LocalDate> parseDates(String input) {
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("ddMMMyyyy", Locale.ENGLISH);

        List<LocalDate> dates = new ArrayList<>();
        String[] parts = input.split(",");

        for (String date : parts) {
            dates.add(LocalDate.parse(date.trim(), formatter));
        }
        return dates;
    }
}

