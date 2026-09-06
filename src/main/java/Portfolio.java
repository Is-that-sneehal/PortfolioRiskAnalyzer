import java.math.BigDecimal;
import java.util.ArrayList;
import java.math.RoundingMode;

public class Portfolio {
    private BigDecimal initialValue;

    private ArrayList<Asset> assets = new ArrayList<>();

    public void addAsset(Asset asset) {
        assets.add(asset);
    }

    public BigDecimal getTotalValue() {
        BigDecimal total = BigDecimal.ZERO;

        for (int i = 0; i < assets.size(); i++) {
            total = total.add(assets.get(i).getValue());
        }

        return total;
    }

    public BigDecimal getWeight(Asset asset){
        BigDecimal weight = BigDecimal.ZERO;
      weight = asset.getValue().divide(getTotalValue(),4,RoundingMode.HALF_UP);
        return weight;

    }

    public Portfolio(BigDecimal initialValue){
        this.initialValue = initialValue;
    }

    public BigDecimal getReturn(){
       BigDecimal currentValue = getTotalValue();
        BigDecimal difference = currentValue.subtract(initialValue);
        return  difference.divide(initialValue,4,RoundingMode.HALF_UP);
    }
}