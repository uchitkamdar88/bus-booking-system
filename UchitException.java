// Custom Exception with my name
class UchitException extends Exception {
    public UchitException(String message) {
        super("ERROR: " + message + " - Please try again.");
    }
}