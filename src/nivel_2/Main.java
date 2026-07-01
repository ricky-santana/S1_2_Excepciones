package nivel_2;

public class Main {
    void main(){

    // InputMismatchException
//    byte byteNumber = ConsoleReader.readByte("Enter a byte");
//    int intNumber = ConsoleReader.readInt("Introduce un int");
//    float floatNumber = ConsoleReader.readFloat("Introduce un Float");
//    double doubleNumber = ConsoleReader.readDouble("Introduce un double");

    // Excepciones personalizadas
    char charVariable = ConsoleReader.readChar("Introduce un Char");
    String stringVariable = ConsoleReader.readString("Introduce un string menor a 100 carácteres");
    boolean yesOrNo = ConsoleReader.readYesNo("Introduce solo 's' o 'n' en minúsculas");


    }
}
