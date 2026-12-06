package app.model;

public class FoodExpiredException extends Exception {
    public FoodExpiredException(String message) {
        super(message);
    }
}
