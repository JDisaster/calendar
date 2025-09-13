package calendar.src;

import java.time.LocalDate;

public class RecurringEvent extends Event {

    private char[] recurranceSequence;
    private LocalDate endDate;

    public RecurringEvent(String name, TimeInterval timeInterval, char[] recurranceSequence, LocalDate startDate,
            LocalDate endDate) {
        super(name, timeInterval, startDate);
        this.recurranceSequence = recurranceSequence;
        this.endDate = endDate;
    }

    public char[] getRecurranceSequence() {
        return recurranceSequence;
    }

    public void setRecurranceSequence(char[] newRecurranceSequence) {
        recurranceSequence = newRecurranceSequence;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate newEndDate) {
        endDate = newEndDate;
    }

    @Override
    public String toString() {
        return name + "\n" + recurranceSequence.toString() + " " + timeInterval + " " + startDate.getMonthValue() + "/"
                + startDate.getDayOfMonth() + "/" + startDate.getYear() + " - " + endDate.getMonthValue() + "/"
                + endDate.getDayOfMonth() + "/" + endDate.getYear();
    }
}
