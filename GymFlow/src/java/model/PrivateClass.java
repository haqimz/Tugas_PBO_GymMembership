package model;

public class PrivateClass extends GymClass {
    private String trainerName;
    private double hourlyRate;

    public void assignTrainer(String trainerName) {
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
