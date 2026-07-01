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

    // Excepciones personalizadas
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
                    data = input.charAt(0);
                    valid = true;
                }
            } catch (CharException e) {
                System.out.println("Error de formato" + e.getMessage());
            }
        }
        return data;
    }
    public static String readString(String message){
        String data = "";
        boolean valid = false;
        System.out.println(message);
        while(!valid) {
            try {
                if (data.length() > 100) {
                    throw new MaxSizeException ("Longitud máxima excedida");
                } else {
                    valid = true;
                }
            } catch (MaxSizeException e) {
                System.out.println("Error de formato:" + e.getMessage());
            }
        }
        return data;



    }


    public static boolean readYesNo(String message){
        boolean output = false;
        System.out.println(message);
        String answer = scanner.nextLine();

        try {
            if (answer.equals("s")){
                output = true;
            } else if (answer.equals("n")) {
                output = false;
            } else {
                throw new YesorNoException("Solo se puede introducir 's' o 'n' en minúsculas ");
            }
        } catch (YesorNoException e) {
            System.out.println("Error de formato" + e.getMessage());
        }
        return output;
    }
}
