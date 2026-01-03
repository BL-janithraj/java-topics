package Day26;

import java.time.LocalDate;
import java.util.*;
import java.util.regex.Pattern;

public class HotelReservationSystem {

    private List<Hotel> hotels = new ArrayList<>();

    // UC-1, UC-2, UC-4, UC-7
    public void addHotel(Hotel hotel) {
        hotels.add(hotel);
    }

    // Validate customer type
    private CustomerType validateCustomer(String input) {
        if (input.equalsIgnoreCase("Regular")) return CustomerType.REGULAR;
        if (input.equalsIgnoreCase("Rewards")) return CustomerType.REWARDS;
        throw new InvalidInputException("Invalid Customer Type");
    }

    // UC-10, UC-11
    public Hotel findCheapestBestRatedHotel(
            String customerType,
            List<LocalDate> dates) {

        CustomerType type = validateCustomer(customerType);

        return hotels.stream()
                .min(Comparator
                        .comparingInt((Hotel h) ->
                                dates.stream()
                                        .mapToInt(d -> h.getRate(d, type))
                                        .sum())
                        .thenComparing(Hotel::getRating, Comparator.reverseOrder())
                )
                .orElseThrow(() -> new InvalidInputException("No Hotel Found"));
    }

    public int calculateTotal(Hotel hotel,
                              List<LocalDate> dates,
                              CustomerType type) {
        return dates.stream()
                .mapToInt(d -> hotel.getRate(d, type))
                .sum();
    }
}

