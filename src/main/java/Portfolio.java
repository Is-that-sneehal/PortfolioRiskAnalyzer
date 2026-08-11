import java.math.BigDecimal;
import java.util.ArrayList;

public class Portfolio {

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
}