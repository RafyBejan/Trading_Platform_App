import java.text.SimpleDateFormat;
import java.util.Date;


public class BuyOrder implements Order {
    private User user;
    private Tradable tradable;
    private int quantity;
    private TradingStrategy strategy;
    private Date timestamp;

    public BuyOrder(User user, Tradable tradable, int quantity, TradingStrategy strategy) {
        this.user = user;
        this.tradable = tradable;
        this.quantity = quantity;
        this.strategy = strategy;
        this.timestamp = new Date();
    }

    @Override
    public boolean execute() {
      
        TradeValidator validator;
        if (tradable.getType().equals("STOCK")) {
            validator = new StockValidator();
        } else {
            validator = new CryptoValidator();
        }

        if (!validator.validate(user, tradable, quantity, "BUY")) {
            return false;
        }

        
        double totalCost = tradable.getPrice() * quantity;
        Market market = Market.getInstance();
        
        if (market.getQuantity(tradable.getSymbol()) < quantity) {
            System.out.println("❌ Not enough quantity in market!");
            return false;
        }

        user.getPortfolio().deductFunds(totalCost);
        user.getPortfolio().addItem(tradable, quantity, strategy);
        market.updateQuantity(tradable.getSymbol(), -quantity);
        
        System.out.println("✅ BUY: " + quantity + " " + tradable.getName() + " at $" + tradable.getPrice() + " (" + strategy.getStrategyName() + ")");
        return true;
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return String.format("[%s] BUY %d %s at $%.2f (%s)", 
            sdf.format(timestamp), quantity, tradable.getName(), tradable.getPrice(), strategy.getStrategyName());
    }
}
