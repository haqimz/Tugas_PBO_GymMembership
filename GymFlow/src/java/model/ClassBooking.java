package model;

import java.time.LocalDateTime;

public class ClassBooking {
    private String bookingId;
    private String memberId;
    private LocalDateTime bookingDate;
    private String bookingStatus;
    private GymClass gymClass;

    public void confirmBooking() {
    }

    public void cancelBooking() {
    }

    public double getTotalPrice() {
        return 0;
    }
}

