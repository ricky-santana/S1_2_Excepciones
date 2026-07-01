package nivel_2;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ConsoleReader {
    private static Scanner scanner = new Scanner (System.in);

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
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Error de formato");
                scanner.nextLine();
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
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Error de formato");
                scanner.nextLine();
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
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Error de formato");
                scanner.nextLine();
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
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Error de formato");
                scanner.nextLine();
            }
        }
        return data;
    }

    // Excepciones personalizadas
    public static char readChar(String message) {
        char data = ' ';
        boolean valid = false;
        System.out.println(message);
        String input;

        while(!valid) {
            input = scanner.nextLine();
            scanner.nextLine();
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
            data = scanner.nextLine();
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
        boolean valid = false;
        System.out.println(message);
        String answer;

        while (!valid) {
            answer = scanner.nextLine();
            try {
                if (!answer.equals("s") && !answer.equals("n")) {
                    throw new YesorNoException("Solo se puede introducir 's' o 'n' en minúsculas ");
                }
                if (answer.equals("s")) {
                    output = true;
                    valid = true;
                }
                if (answer.equals("n")) {
                    output = false;
                    valid = true;
                }
            } catch (YesorNoException e) {
                System.out.println("Error de formato" + e.getMessage());
            }
        }
        return output;
    }
}

// Revisión por David