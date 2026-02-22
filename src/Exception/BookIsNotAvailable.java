package Exception;

public class BookIsNotAvailable extends RuntimeException {
  public BookIsNotAvailable(String message) {
    super(message);
  }
}
