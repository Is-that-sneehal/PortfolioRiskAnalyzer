public class AssetHistory {

    private Asset asset;
    private HistoricalPrices prices;

    public AssetHistory(Asset asset, HistoricalPrices prices) {
        this.asset = asset;
        this.prices = prices;
    }

    public Asset getAsset() {
        return asset;
    }

    public HistoricalPrices getPrices() {
        return prices;
    }
}