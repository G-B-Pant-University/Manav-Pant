public class BillTest {

    public static void main(String[] args) {

        CustomerDAO customerDAO = new CustomerDAO();
        ProductDAO productDAO = new ProductDAO();

        Customer c = customerDAO.searchCustomer(1);

        Product p1 = productDAO.searchProduct(101);
        Product p2 = productDAO.searchProduct(102);

        if (c == null || p1 == null || p2 == null) {
            System.out.println("Required Record Not Found!");
            return;
        }

        Cart cart = new Cart();

        cart.addToCart(p1, 2);
        cart.addToCart(p2, 3);

        Bill bill = new Bill(c, cart);

        bill.displayBill();
    }
}