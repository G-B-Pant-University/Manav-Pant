public class CartTest {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        Cart cart = new Cart();

        Product p1 = dao.searchProduct(101);
        Product p2 = dao.searchProduct(102);

        if (p1 != null) {
            cart.addToCart(p1, 2);
        }

        if (p2 != null) {
            cart.addToCart(p2, 3);
        }

        cart.displayCart();
    }
}