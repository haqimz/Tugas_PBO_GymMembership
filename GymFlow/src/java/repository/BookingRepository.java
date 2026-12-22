package repository;

import model.ClassBooking;
import java.util.List;

/**
 * Repository for managing class bookings.
 */
public interface BookingRepository {
    void save(ClassBooking booking);
    ClassBooking findById(int id);
    List<ClassBooking> findAll();
    void delete(int id);
}