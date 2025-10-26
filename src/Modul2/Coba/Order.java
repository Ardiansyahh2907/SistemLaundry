package Modul2.Coba;

public class Order {
    public double price;
    public int quantity;

    public double calculateTotal(){
        double discount = getDiscount();

        double subtotal = price * quantity;
        double total = subtotal - (subtotal * discount);
        return total;
    }

    private double getDiscount() {
        double discount = 0.0;
        if (price > 100000) {
            discount = 0.1;
        }else if (price > 50000) {
            discount = 0.05;
        }
        return discount;
    }
}
