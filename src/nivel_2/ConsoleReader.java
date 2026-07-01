package nivel_2;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ConsoleReader {
    private static Scanner scanner;

    public ConsoleReader() {
    }

    public static byte readByte(String message){
        byte data = 0;
        boolean valid = false;
        System.out.println(message);

        while (!valid) {
            try {
                data = scanner.nextByte();
                valid = true;
            } catch (InputMismatchException e) {
                System.out.println("Error de formato");
            }
        }
        return data;
    };
    public static int readInt(String message);
    public static float readFloat(String message);
    public static double readDouble(String message);
}
