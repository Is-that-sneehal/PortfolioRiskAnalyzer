import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        HistoricalPrices applePrices = new HistoricalPrices();
        applePrices.addPrice(BigDecimal.valueOf(100));
        applePrices.addPrice(BigDecimal.valueOf(110));
        applePrices.addPrice(BigDecimal.valueOf(132));
        applePrices.addPrice(BigDecimal.valueOf(171.6));

        HistoricalPrices microsoftPrices = new HistoricalPrices();
        microsoftPrices.addPrice(BigDecimal.valueOf(100));
        microsoftPrices.addPrice(BigDecimal.valueOf(105));
        microsoftPrices.addPrice(BigDecimal.valueOf(120.75));
        microsoftPrices.addPrice(BigDecimal.valueOf(145));

        RiskAnalyzer analyzer = new RiskAnalyzer();

        BigDecimal correlation =
                analyzer.calculateCorrelation(
                        applePrices,
                        microsoftPrices
                );

        System.out.println("Correlation: " + correlation);
    }
}