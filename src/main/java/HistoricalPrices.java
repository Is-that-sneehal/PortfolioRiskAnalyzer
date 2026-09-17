import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;

public class HistoricalPrices {
  private ArrayList<BigDecimal> prices = new ArrayList<>();
  public void addPrice(BigDecimal price){
        prices.add(price);
  }


private ArrayList<BigDecimal> returns = new ArrayList<>();

public ArrayList<BigDecimal> getReturns(){
  returns.clear();
    for(int i = 0;i<prices.size()-1;i++){
       BigDecimal current = prices.get(i);
        BigDecimal next = prices.get(i+1);
        returns.add((next.subtract(current)).divide(current, 4, RoundingMode.HALF_UP));
        
        
    }
    return returns;
}

public BigDecimal getVolatality(){
    ArrayList<BigDecimal> returns = getReturns();
    BigDecimal mean = BigDecimal.ZERO;
    BigDecimal sum = BigDecimal.ZERO;
    BigDecimal n  = BigDecimal.valueOf(returns.size());
    for(int i = 0;i<returns.size();i++){
      sum = sum.add(returns.get(i));
    }

    mean = sum.divide(n,4,RoundingMode.HALF_UP);

    BigDecimal squaredSum  = BigDecimal.ZERO;

    for(int i = 0;i<returns.size();i++){
      BigDecimal subtract = mean.subtract(returns.get(i));
      BigDecimal sqaure = subtract.multiply(subtract);
      squaredSum = squaredSum.add(sqaure);
     }

BigDecimal variance = squaredSum.divide(
    n.subtract(BigDecimal.ONE),
    4,
    RoundingMode.HALF_UP
);

    return BigDecimal.valueOf(Math.sqrt(variance.doubleValue()));


}


}
