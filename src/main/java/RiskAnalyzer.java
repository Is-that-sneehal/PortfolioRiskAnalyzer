import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;

public class RiskAnalyzer {

    private ArrayList<AssetHistory> assets = new ArrayList<>();

    public void addAsset(Asset asset, HistoricalPrices prices) {
        assets.add(new AssetHistory(asset, prices));
    }

    public int getNumberOfAssets() {
        return assets.size();
    }

    public BigDecimal calculateCovariance(
    ArrayList<BigDecimal> returnsA,
    ArrayList<BigDecimal> returnsB
){
    int a = returnsA.size();
    int b = returnsB.size();
    BigDecimal meanA = BigDecimal.valueOf(0);
    BigDecimal meanB = BigDecimal.valueOf(0);
    BigDecimal sumA = BigDecimal.valueOf(0);
    BigDecimal sumB = BigDecimal.valueOf(0);
    BigDecimal covarianceSum = BigDecimal.ZERO;
    for(int i = 0;i<returnsA.size();i++){
        sumA = sumA.add(returnsA.get(i));
        }
for(int i = 0;i<returnsB.size();i++){
        sumB = sumB.add(returnsB.get(i));
        }

meanA = sumA.divide(BigDecimal.valueOf(a),4,RoundingMode.HALF_UP);
meanB = sumB.divide(BigDecimal.valueOf(b),4,RoundingMode.HALF_UP);

for (int i = 0; i < returnsA.size(); i++) {

    BigDecimal deviationA = returnsA.get(i).subtract(meanA);
    BigDecimal deviationB = returnsB.get(i).subtract(meanB);
    BigDecimal product = deviationA.multiply(deviationB);
     covarianceSum = covarianceSum.add(product);

}

    BigDecimal covariance = covarianceSum.divide(
    BigDecimal.valueOf(returnsA.size()).subtract(BigDecimal.ONE),
    4,
    RoundingMode.HALF_UP
);
return covariance;
}
public BigDecimal calculateCorrelation(HistoricalPrices pricesA,HistoricalPrices pricesB){
    BigDecimal volatalityA = pricesA.getVolatality();
    BigDecimal volatalityB = pricesB.getVolatality();
    BigDecimal co = calculateCovariance(pricesA.getReturns(), pricesB.getReturns());
    BigDecimal mul = volatalityA.multiply(volatalityB);
    return co.divide(mul,4,RoundingMode.HALF_UP);
}
}