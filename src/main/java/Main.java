import java.math.BigDecimal;

public class Main {
    public static void main(String[] args){
   Asset aapl = new Asset("AAPL",10, BigDecimal.valueOf(2000));
   Asset msft = new Asset("MSFT",5,BigDecimal.valueOf(6000));
     Asset nvda = new Asset("NVDA", 2, BigDecimal.valueOf(1000));

     Portfolio portfolio = new Portfolio(BigDecimal.valueOf(9000));
    portfolio.addAsset(aapl);
    portfolio.addAsset(msft);
    portfolio.addAsset(nvda);

     System.out.println("Total: " + portfolio.getTotalValue());


        System.out.println("AAPL Weight: " + portfolio.getWeight(aapl));
        System.out.println("MSFT Weight: " + portfolio.getWeight(msft));
        System.out.println("NVDA Weight: " + portfolio.getWeight(nvda));

System.out.println(portfolio.getReturn());

}
}