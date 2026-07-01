package nivel_1;

import java.util.ArrayList;

public class Main {
    void main(){

        // Prueba out of bonds
        ArrayList<Product> products = new ArrayList<>();

        try {
            products.get(2);
        } catch (IndexOutOfBoundsException ioob) {
            System.out.println("Esa posición no existe en la lista, error:" + ioob.getMessage());
        }

    }
}
