public class Alphabet1 {
    public static final String UPPERCASE ="ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public static final String LOWERCASE ="abcdefghijklmnopqrstuvwxyz";
    public static final String NUMBERS = "1234567890";
    public static final String SYMBOLS = "!@#$%^&*()-_=+\\/~";
    private final StringBuilder pool;

public Alphabet1(boolean Uppercase, boolean Numbers, boolean Lowercase, boolean Symbols) {
    pool = new StringBuilder();
}
}
