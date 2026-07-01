package nivel_2;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ConsoleReader {
    private static Scanner scanner;

    public ConsoleReader() {
    }

    // InputMismatchException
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
    public static int readInt(String message){
        int data = 0;
        boolean valid = false;
        System.out.println(message);

        while(!valid) {
            try {
                data = scanner.nextInt();
                valid = true;
            } catch (InputMismatchException e) {
                System.out.println("Error de formato");
            }
        }
        return data;
    }
    public static float readFloat(String message){
        float data = 0f;
        boolean valid = false;
        System.out.println(message);

        while(!valid) {
            try {
                data = scanner.nextFloat();
                valid = true;
            } catch (InputMismatchException e) {
                System.out.println("Error de formato");
            }
        }
        return data;
    }
    public static double readDouble(String message){
        double data = 0d;
        boolean valid = false;
        System.out.println(message);

        while(!valid) {
            try {
                data = scanner.nextDouble();
                valid = true;
            } catch (InputMismatchException e) {
                System.out.println("Error de formato");
            }
        }
        return data;
    }

    // Excepción personalizada
    public static char readChar(String message) throws CharException {
        char data = ' ';
        boolean valid = false;
        System.out.println(message);
        String input = scanner.nextLine();

        while(!valid) {
            try {
                if (input.length() > 1) {
                    throw new CharException("Has introducido más de un carácter");
                } else {
                    valid = true;
                }
            } catch (CharException e) {
                System.out.println("Error de formato" + e.getMessage());
            }
        }
        return data;
    }
    // Només accepta un únic caràcter. Si se n’introdueix més d’un, llença una excepció personalitzada.

    public static String readString(String message);
    // Llegeix una cadena tal com es rep, però podries validar longitud mínima o contingut si cal.

    public static boolean readYesNo(String message);
    // Si l’usuari/ària introdueix “s” (minúscula), retorna true. Si introdueix “n”, retorna false.
    // Qualsevol altra entrada hauria de generar una excepció personalitzada.
}
