import java.util.Scanner;

public class Payment {

    String paymentType;
    String status = "Pending";

    public boolean makePayment(double total, Scanner sc) {

        System.out.println("\n===== PAYMENT SYSTEM =====");

        System.out.println("Payable Amount: " + total);

        System.out.println("1. Cash");
        System.out.println("2. Card");
        System.out.println("3. UPI");

        System.out.print("Select Payment Method: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                paymentType = "Cash";

                System.out.print("Enter Cash Amount: ");
                double cash = sc.nextDouble();

                if (cash >= total) {

                    System.out.println("Change: " + (cash - total));

                } else {

                    status = "Failed";
                    System.out.println("Insufficient Cash!");
                    return false;
                }

                break;

            case 2:
                paymentType = "Card";
                break;

            case 3:
                paymentType = "UPI";
                break;

            default:
                status = "Failed";
                System.out.println("Invalid Payment Method!");
                return false;
        }

        status = "Success";

        System.out.println("Payment Successful!");
        System.out.println("Payment Method: " + paymentType);

        return true;
    }
}