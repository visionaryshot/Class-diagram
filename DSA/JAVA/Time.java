public class Time {
    private int hour;
    private int minute;
    private int second;

    public void setTime(int hour, int minute, int second) {
        if (hour < 0 || hour > 23) throw new IllegalArgumentException("Hour out  of range");
        if (minute < 0 || minute > 59) throw new IllegalArgumentException("Minute out  of range");
        if (second < 0 || second > 59) throw new IllegalArgumentException("Second out  of range");
    }
}

