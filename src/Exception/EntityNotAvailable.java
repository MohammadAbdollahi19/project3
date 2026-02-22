package Exception;

public class EntityNotAvailable extends RuntimeException {
    public EntityNotAvailable(String message) {
        super(message);
    }
}
