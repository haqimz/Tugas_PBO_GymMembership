package model;

public class GroupClass extends GymClass {
    private String roomNumber;
    private int maxGroupSize;

    public boolean checkRoomAvailability() {
        return false;
    }

    @Override
    public String getDetails() {
        return null;
    }

    @Override
    public boolean isFull() {
        return false;
    }

    @Override
    public double calculatePrice() {
        return 0;
    }
}