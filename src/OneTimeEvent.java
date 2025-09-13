package calendar.src;

import java.time.LocalDate;

public class OneTimeEvent extends Event {

    public OneTimeEvent(String name, TimeInterval timeInterval, LocalDate date) {
        super(name, timeInterval, date);
    }

    @Override
    public String toString() {
        return name + ": " + timeInterval + " " + startDate.getMonthValue() + "/" + startDate.getDayOfMonth() + "/"
                + startDate.getYear();
    }
}
