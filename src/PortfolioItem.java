
public class PortfolioItem {
    private Tradable tradable;
    private int quantity;
    private TradingStrategy strategy;
    private long purchaseTime;

    public PortfolioItem(Tradable tradable, int quantity, TradingStrategy strategy) {
        this.tradable = tradable;
        this.quantity = quantity;
        this.strategy = strategy;
        this.purchaseTime = System.currentTimeMillis();
    }

    public Tradable getTradable() {
        return tradable;
    }

    public int getQuantity() {
        return quantity;
    }

    public void addQuantity(int amount) {
        this.quantity += amount;
    }

    public void removeQuantity(int amount) {
        this.quantity -= amount;
    }

    public TradingStrategy getStrategy() {
        return strategy;
    }

    public long getPurchaseTime() {
        return purchaseTime;
    }
}
