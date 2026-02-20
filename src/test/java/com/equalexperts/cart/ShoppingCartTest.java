class ShoppingCartTest{

    @Test
    void testCartCalculation(){
        ShoppingCart cart=new ShoppingCart();
        cart.addProduct("cornflakes", 2);
        cart.addProduct("weetabix", 1);

        ShoppingCart.CartState state= cart.calculateState();

        assertEquals(new BigDecimal("15.02"), state.subtotal());
        assertEquals(new BigDecimal("1.88"), state.tax());
        assertEquals(new BigDecimal("16.90"), state.total());
    }
}