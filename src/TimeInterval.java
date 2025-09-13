package calendar.src;

public class TimeInterval implements Comparable<TimeInterval> {

    private int startTime;
    private int endTime;

    public TimeInterval(int startTime, int endTime) {
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public int getStartTime() {
        return startTime;
    }

    public void setStartTime(int newStartTime) {
        startTime = newStartTime;
    }

    public int getEndTime() {
        return endTime;
    }

    public void setEndTime(int newEndTime) {
        endTime = newEndTime;
    }

    public boolean timeOverlap(TimeInterval other) {
        int start1 = this.startTime;
        int end1 = this.endTime;
        int start2 = other.startTime;
        int end2 = other.endTime;

        if (end1 <= start1) {
            end1 += 2400;
        }
        if (end2 <= start2) {
            end2 += 2400;
        }
        return start1 < end2 && start2 < end1;
    }

    public int compareTo(TimeInterval other) {
        if (this.startTime < other.startTime) {
            return -1;
        } else if (this.startTime > other.startTime) {
            return 1;
        }
        return 0;
    }

    @Override
    public String toString() {
        return startTime / 100 + ":" + startTime % 100 + " - " + endTime / 100 + ":" + endTime % 100;
    }
}