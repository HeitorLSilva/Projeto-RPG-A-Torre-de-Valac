package torre.input;

import java.util.Scanner;

public class InputManager {

    private static final Scanner scanner = new Scanner(System.in);

    public static boolean inicializarInputManager() {
        return true;
    }

    public static int aguardarEntradaCombate() {
        return scanner.nextInt();
    }

    public static void finalizarInputManager() {}
}
