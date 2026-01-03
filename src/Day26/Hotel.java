package Day26;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class Hotel {
    private String name;
    private int rating;

    private int regularWeekdayRate;
    private int regularWeekendRate;
    private int rewardWeekdayRate;
    private int rewardWeekendRate;

    public Hotel(String name, int rating,
                 int regularWeekdayRate, int regularWeekendRate,
                 int rewardWeekdayRate, int rewardWeekendRate) {
        this.name = name;
        this.rating = rating;
        this.regularWeekdayRate = regularWeekdayRate;
        this.regularWeekendRate = regularWeekendRate;
        this.rewardWeekdayRate = rewardWeekdayRate;
        this.rewardWeekendRate = rewardWeekendRate;
    }

    public String getName() { return name; }
    public int getRating() { return rating; }

    public int getRate(LocalDate date, CustomerType type) {
        boolean isWeekend = date.getDayOfWeek() == DayOfWeek.SATURDAY
                || date.getDayOfWeek() == DayOfWeek.SUNDAY;

        if (type == CustomerType.REGULAR) {
            return isWeekend ? regularWeekendRate : regularWeekdayRate;
        } else {
            return isWeekend ? rewardWeekendRate : rewardWeekdayRate;
        }
    }
}

