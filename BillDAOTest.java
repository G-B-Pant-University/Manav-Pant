import java.util.Scanner;

public class BillDAOTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CustomerDAO customerDAO = new CustomerDAO();
        ProductDAO productDAO = new ProductDAO();

        Customer c = customerDAO.searchCustomer(1);
        Product p = productDAO.searchProduct(101);

        if (c == null || p == null) {
            System.out.println("Record Not Found!");
            sc.close();
            return;
        }

        Cart cart = new Cart();

        cart.addToCart(p, 1);

        if (cart.count == 0) {
            sc.close();
            return;
        }

        Bill bill = new Bill(c, cart);

        bill.displayBill();

        Payment payment = new Payment();

        if (payment.makePayment(bill.total, sc)) {

            BillDAO dao = new BillDAO();

            dao.saveBill(bill, payment);
        }

        sc.close();
    }
}