
public class DayTradingStrategy implements TradingStrategy {
    
    @Override
    public double calculateFee(Tradable tradable, int quantity, long purchaseTime) {
        long currentTime = System.currentTimeMillis();
        long hoursPassed = (currentTime - purchaseTime) / (1000 * 60 * 60);
        

        if (hoursPassed > 24) {
            return tradable.getPrice() * quantity * 0.05;
        }
        return 0.0;
    }

    @Override
    public String getStrategyName() {
        return "Day Trading";
    }
}
