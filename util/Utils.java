package torre.util;

public class Utils {

    public static void clearScreen() {
        for (int i = 0; i < 30; i++) System.out.println();
    }

    public static void waitEnter() {
        try {
            System.in.read();
            System.in.read();
        } catch (Exception ignored) {}
    }
}
