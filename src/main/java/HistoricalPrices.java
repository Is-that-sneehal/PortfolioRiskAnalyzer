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
    for(int i = 0;i<prices.size()-1;i++){
       BigDecimal current = prices.get(i);
        BigDecimal next = prices.get(i+1);
        returns.add((next.subtract(current)).divide(current, 4, RoundingMode.HALF_UP));
        
        
    }
    return returns;
}

}
