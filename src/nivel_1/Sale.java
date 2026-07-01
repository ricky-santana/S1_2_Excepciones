package nivel_1;

import java.util.ArrayList;

public class Sale {
    private ArrayList<Product> products;
    private double totalPrice;

    public Sale(ArrayList<Product> products, double totalPrice) {
        this.products = products;
        this.totalPrice = totalPrice;
    }

    public double calculateTotal () throws EmptySaleException {
       double total = 0d;
        if (products.isEmpty()){
            throw new EmptySaleException("Para hacer una venta deben haber productos");
        } else {
            for (Product p : products){
              total += p.getPrice();
            }
        }
        return total;
    }

}
