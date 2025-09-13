package calendar.src;

import java.time.LocalDate;

public abstract class Event implements Comparable<Event> {

    protected String name;
    protected TimeInterval timeInterval;
    protected LocalDate startDate;

    public Event(String name, TimeInterval timeInterval, LocalDate startDate) {
        this.name = name;
        this.timeInterval = timeInterval;
        this.startDate = startDate;
    }

    public String getName() {
        return name;
    }

    public void setName(String newName) {
        name = newName;
    }

    public TimeInterval getTimeInterval() {
        return timeInterval;
    }

    public void setTimeInterval(TimeInterval newTimeInterval) {
        timeInterval = newTimeInterval;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate newStartDate) {
        startDate = newStartDate;
    }

    public int compareTo(Event other) {
        if (this.startDate.isBefore(other.startDate)) {
            return -1;
        } else if (this.startDate.isAfter(other.startDate)) {
            return 1;
        } else {
            return this.timeInterval.compareTo(other.timeInterval);
        }
    }

    public abstract String toString();
}