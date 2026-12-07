import java.util.Scanner;

public class SearchBillTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BillDAO dao = new BillDAO();

        System.out.print("Enter Bill ID: ");

        int id = sc.nextInt();

        dao.searchBill(id);

        sc.close();
    }
}