import java.math.BigDecimal;

public class Main {

public static void main(String[] args) {
    HistoricalPrices prices = new HistoricalPrices();
  prices.addPrice(BigDecimal.valueOf(110));
  prices.addPrice(BigDecimal.valueOf(120));
  prices.addPrice(BigDecimal.valueOf(103));
  prices.addPrice(BigDecimal.valueOf(118));


  System.out.println(prices.getVolatality());
}
}
