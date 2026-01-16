
public class LongTermStrategy implements TradingStrategy {
    
    @Override
    public double calculateFee(Tradable tradable, int quantity, long purchaseTime) {
        return 0.0; 
    }

    @Override
    public String getStrategyName() {
        return "Long-term";
    }
}
