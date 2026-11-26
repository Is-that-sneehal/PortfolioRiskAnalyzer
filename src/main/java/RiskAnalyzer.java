import java.math.BigDecimal;
import java.math.MathContext;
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


public BigDecimal calculatePortfolioVolatility(
    BigDecimal weightA,
    BigDecimal weightB,
    BigDecimal volatilityA,
    BigDecimal volatilityB,
    BigDecimal covariance
){
    BigDecimal weightSquareA = weightA.multiply(weightA);
    BigDecimal weightSquareB = weightB.multiply(weightB);
    BigDecimal portfolioVolatalitysquareA = volatilityA.multiply(volatilityA);
     BigDecimal portfolioVolatalitysquareB = volatilityB.multiply(volatilityB);
    BigDecimal mixTerm = weightA.multiply(weightB);
    BigDecimal halfMixTerm = mixTerm.multiply(BigDecimal.TWO);
    BigDecimal finalMixTerm = halfMixTerm.multiply(covariance);
    BigDecimal A = weightSquareA.multiply(portfolioVolatalitysquareA);
      BigDecimal B = weightSquareB.multiply(portfolioVolatalitysquareB);


    BigDecimal sum = finalMixTerm.add(A).add(B);

    MathContext mc = new MathContext(4, RoundingMode.HALF_UP);

    BigDecimal result = sum.sqrt(mc);


    return result;

}


public BigDecimal[][] calculateCovarianceMatrix() {

    int n = assets.size();

    BigDecimal[][] matrix = new BigDecimal[n][n];

    for(int i = 0; i < n; i++) {
        for(int j = 0; j < n; j++) {

            matrix[i][j] = calculateCovariance(
                assets.get(i).getPrices().getReturns(),
                assets.get(j).getPrices().getReturns()
            );

        }
    }

    return matrix;
}

public BigDecimal calculateTotalPortfolioValue() {

    BigDecimal total = BigDecimal.ZERO;

    for(int i = 0; i < assets.size(); i++) {

        total = total.add(
            assets.get(i).getAsset().getValue()
        );
    }

    return total;
}

public BigDecimal[] calculatePortfolioWeights() {

    int n = assets.size();

    BigDecimal[] weights = new BigDecimal[n];

    BigDecimal total = calculateTotalPortfolioValue();

    for(int i = 0; i < n; i++) {

        BigDecimal value = assets.get(i).getAsset().getValue();

        weights[i] = value.divide(total, 8, RoundingMode.HALF_UP);
    }

    return weights;
}
public BigDecimal calculatePortfolioVolatility() {

    int n = assets.size();

    BigDecimal[] weights = calculatePortfolioWeights();

    BigDecimal[][] matrix = calculateCovarianceMatrix();

    BigDecimal sum = BigDecimal.ZERO;

    for(int i = 0; i < n; i++) {
        for(int j = 0; j < n; j++) {

            BigDecimal product = weights[i]
                    .multiply(weights[j])
                    .multiply(matrix[i][j]);

            sum = sum.add(product);
        }
    }

    // Using 8 significant digits for precision
    MathContext mc = new MathContext(8, RoundingMode.HALF_UP);

    // Assumes non-negative portfolio variance
    return sum.sqrt(mc);
}
public BigDecimal calculateExpectedPortfolioReturn() {

    int n = assets.size();

    BigDecimal[] weights = calculatePortfolioWeights();

    BigDecimal totalReturn = BigDecimal.ZERO;

    for(int i = 0; i < n; i++) {

        ArrayList<BigDecimal> returns =
                assets.get(i).getPrices().getReturns();

        BigDecimal sum = BigDecimal.ZERO;

        for(int j = 0; j < returns.size(); j++) {
            sum = sum.add(returns.get(j));
        }

        BigDecimal averageReturn = sum.divide(
                BigDecimal.valueOf(returns.size()),
                8, RoundingMode.HALF_UP
        );

        BigDecimal weightedReturn =
                weights[i].multiply(averageReturn);

        totalReturn = totalReturn.add(weightedReturn);
    }

    return totalReturn;
}

}