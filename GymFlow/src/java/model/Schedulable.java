package model;

/**
 * Interface for schedulable entities in the GymFlow system.
 */
import java.time.LocalDateTime;

public interface Schedulable {
    void assignSchedule(LocalDateTime time);
    void cancelSchedule();
}
