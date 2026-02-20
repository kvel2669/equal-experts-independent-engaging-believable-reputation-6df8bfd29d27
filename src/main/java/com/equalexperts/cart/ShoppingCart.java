


public class ShoppingCart{
    private static final BigDecimal TAX_RATE = BigDecimal.valueOf(0.125);
    private final Map<String,Integer> items= new HashMap<>();
    private final PriceService priceService = new PriceService();

    public void addProduct(String productName, int quantity){
        items.merge(productName.tolowerCase(), quantity, Integer::sum);
    }

    public CartState calculateState(){
        BigDecimal subtotal = items.entrySet().stream()
                .map(entry -> priceService.getPrice(entry.getKey()))
                .multiply(BigDecimal.valueOf(entry.getValue())))
        .reduce(BigDecimal.ZERO, BigDecimal::add);

    BigDecimal tax = subtotal.multiply(TAX_RATE),setScale(2, RoundingMode.UP);
    BigDecimal total = subtotal.add(tax).setScale(2, RoundingMode.UP);

    return new CartState(subtotal.setScale(2, RoundingMode.UP), tax, total, Map.copyOf(items));
    }

}

class PriceService{
    private static final String BASE_URL = "https://equalexperts.github.io/test-data/"
    private final HttpClient client = HttpClient.newHttpClient();

    public BigDecimal getPrice(String productName){
        try{
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + productName + ".json"))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            String body = response.body();
            String priceStr= body.replaceAll("[^0-9.]","");
            return new BigDecimal(priceStr);
        } catch(Exception exception){
            throw new RuntimeException("Failed to fetch price for product: "+ productName, exception);
        }
    }
}
public record CartState(BigDecimal subTotal, BigDecimal tax, BigDecimal total, Map<String,Integer> items) {}
