class InvalidDataFormatException extends Exception {
    public InvalidDataFormatException(String message) {
        super(message);
    }
}

class DataOverflowException extends Exception {
    public DataOverflowException(String message) {
        super(message);
    }
}

class DataProcessor {
    double processData(String input) {
        return 0.0; // Placeholder: Implement data processing
    }
}

public class DataProcessing {
    public static void main(String[] args) {
        DataProcessor processor = new DataProcessor();
        String input = "100 200 abc 1500 300";
        // Placeholder: Add demo code to test data processing
    }
}