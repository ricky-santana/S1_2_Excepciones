package nivel_1;

import java.util.ArrayList;

public class Sale {
    private ArrayList<Product> products;
    private double totalPrice;

    public Sale(ArrayList<Product> products) {
        this.products = products;
        this.totalPrice = this.calculateTotal();
    }

    public double calculateTotal () {
       double price = 0;
        if (products.isEmpty()){
            throw new EmptySaleException("Para hacer una venta deben haber productos");
        }
        for (Product p : products){
          price += p.getPrice();
        }
        return price;
    }

    public double getTotalPrice() {
        return totalPrice;
    }
}
