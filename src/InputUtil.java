public class InputUtil {
    // Validates movement input
    public static boolean isValidMove(String input) {
        return input.length() == 1 && ("WASD".contains(input));
    }
}
