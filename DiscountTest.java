public class DiscountTest {

    public static void main(String[] args) {

        Discount d = new Discount();

        double subtotal = 4200;

        double discount = d.calculateDiscount(subtotal, "Premium");

        double total = subtotal - discount;

        System.out.println("Subtotal: " + subtotal);
        System.out.println("Discount: " + discount);
        System.out.println("Final Amount: " + total);
    }
}