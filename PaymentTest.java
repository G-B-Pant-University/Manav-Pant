import java.util.Scanner;

public class PaymentTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Payment payment = new Payment();

        payment.makePayment(3780, sc);

        sc.close();
    }
}