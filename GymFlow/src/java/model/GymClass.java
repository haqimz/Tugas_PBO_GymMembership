package model;
/**
 *
 * @author HP
 */
import java.time.LocalDateTime;

public abstract class GymClass implements Schedulable {
    protected String classId;
    protected String className;
    protected LocalDateTime scheduleTime;
    protected int capacity;
    protected int bookedCount;

    @Override
    public void assignSchedule(LocalDateTime time) {
        this.scheduleTime = time;
    }

    @Override
    public void cancelSchedule() {
        this.scheduleTime = null;
    }

    public abstract String getDetails();
    public abstract boolean isFull();
    public abstract double calculatePrice();
}
