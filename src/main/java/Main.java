import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        // 1. Create assets
        Asset apple = new Asset("AAPL", 10, BigDecimal.valueOf(171.6));
        Asset microsoft = new Asset("MSFT", 5, BigDecimal.valueOf(145));
        Asset google = new Asset("GOOGL", 8, BigDecimal.valueOf(171.6));

        // 2. Create historical price objects
        HistoricalPrices applePrices = new HistoricalPrices();
        HistoricalPrices microsoftPrices = new HistoricalPrices();
        HistoricalPrices googlePrices = new HistoricalPrices();

        // 3. Add Apple's historical prices
        applePrices.addPrice(BigDecimal.valueOf(100));
        applePrices.addPrice(BigDecimal.valueOf(110));
        applePrices.addPrice(BigDecimal.valueOf(132));
        applePrices.addPrice(BigDecimal.valueOf(171.6));

        // 4. Add Microsoft's historical prices
        microsoftPrices.addPrice(BigDecimal.valueOf(100));
        microsoftPrices.addPrice(BigDecimal.valueOf(105));
        microsoftPrices.addPrice(BigDecimal.valueOf(120.75));
        microsoftPrices.addPrice(BigDecimal.valueOf(145));

        // 5. Add Google's historical prices
        googlePrices.addPrice(BigDecimal.valueOf(100));
        googlePrices.addPrice(BigDecimal.valueOf(120));
        googlePrices.addPrice(BigDecimal.valueOf(132));
        googlePrices.addPrice(BigDecimal.valueOf(171.6));

        // 6. Create RiskAnalyzer object
        RiskAnalyzer analyzer = new RiskAnalyzer();

        // 7. Add assets to portfolio
        analyzer.addAsset(apple, applePrices);
        analyzer.addAsset(microsoft, microsoftPrices);
        analyzer.addAsset(google, googlePrices);

        System.out.println("===== PORTFOLIO RISK ANALYZER =====");

        // 8. Number of assets
        System.out.println("\nNumber of Assets: "
                + analyzer.getNumberOfAssets());

        // 9. Individual asset values
        System.out.println("\n--- Asset Values ---");

        System.out.println("AAPL: " + apple.getValue());
        System.out.println("MSFT: " + microsoft.getValue());
        System.out.println("GOOGL: " + google.getValue());

        // 10. Historical returns
        System.out.println("\n--- Historical Returns ---");

        System.out.println("AAPL: " + applePrices.getReturns());
        System.out.println("MSFT: " + microsoftPrices.getReturns());
        System.out.println("GOOGL: " + googlePrices.getReturns());

        // 11. Individual asset volatility
        System.out.println("\n--- Individual Volatility ---");

        System.out.println("AAPL: " + applePrices.getVolatality());
        System.out.println("MSFT: " + microsoftPrices.getVolatality());
        System.out.println("GOOGL: " + googlePrices.getVolatality());

        // 12. Correlation
        System.out.println("\n--- Correlation ---");

        System.out.println("AAPL - MSFT: "
                + analyzer.calculateCorrelation(applePrices, microsoftPrices));

        System.out.println("AAPL - GOOGL: "
                + analyzer.calculateCorrelation(applePrices, googlePrices));

        System.out.println("MSFT - GOOGL: "
                + analyzer.calculateCorrelation(microsoftPrices, googlePrices));

        // 13. Covariance matrix
        System.out.println("\n--- Covariance Matrix ---");

        BigDecimal[][] matrix = analyzer.calculateCovarianceMatrix();

        for(int i = 0; i < matrix.length; i++) {
            for(int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }

        // 14. Total portfolio value
        System.out.println("\n--- Total Portfolio Value ---");

        System.out.println(analyzer.calculateTotalPortfolioValue());

        // 15. Portfolio weights
        System.out.println("\n--- Portfolio Weights ---");

        BigDecimal[] weights = analyzer.calculatePortfolioWeights();

        String[] symbols = {"AAPL", "MSFT", "GOOGL"};

        for(int i = 0; i < weights.length; i++) {
            System.out.println(symbols[i] + ": "
                    + weights[i].multiply(BigDecimal.valueOf(100)) + "%");
        }

        // 16. Expected portfolio return
        System.out.println("\n--- Expected Portfolio Return ---");

        BigDecimal expectedReturn =
                analyzer.calculateExpectedPortfolioReturn();

        System.out.println(
                expectedReturn.multiply(BigDecimal.valueOf(100)) + "%"
        );

        // 17. Overall portfolio volatility
        System.out.println("\n--- Portfolio Volatility ---");

        BigDecimal volatility =
                analyzer.calculatePortfolioVolatility();

        System.out.println(
                volatility.multiply(BigDecimal.valueOf(100)) + "%"
        );

        System.out.println("\n===== ANALYSIS COMPLETED =====");
    }
}