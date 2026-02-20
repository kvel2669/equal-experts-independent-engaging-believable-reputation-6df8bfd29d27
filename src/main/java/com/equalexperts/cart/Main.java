



public class Main{

    public static void main(String[] args){
        ShoppingCart cart = new ShoppingCart();
        cart.addProduct("cornflakes", 2);
        cart.addProduct("weetabix", 1);

        ShoppingCart.CartState state= cart.calculateState();
        System.out.println("Subtotal: "+state.subtotal());
        System.out.println("Tax: "+state.tax());
        System.out.println("Total: "+state.total());
        System.out.println("Items: "+state.items());

    }
}