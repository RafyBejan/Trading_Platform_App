import java.text.SimpleDateFormat;
import java.util.Date;


public class SellOrder implements Order {
    private User user;
    private Tradable tradable;
    private int quantity;
    private Date timestamp;

    public SellOrder(User user, Tradable tradable, int quantity) {
        this.user = user;
        this.tradable = tradable;
        this.quantity = quantity;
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

        if (!validator.validate(user, tradable, quantity, "SELL")) {
            return false;
        }

      
        Portfolio portfolio = user.getPortfolio();
        PortfolioItem item = portfolio.getItem(tradable.getSymbol());
        
        if (item == null || item.getQuantity() < quantity) {
            System.out.println("❌ You don't own enough " + tradable.getName());
            return false;
        }

        
        double fee = item.getStrategy().calculateFee(tradable, quantity, item.getPurchaseTime());
        double totalRevenue = (tradable.getPrice() * quantity) - fee;
        
        if (fee > 0) {
            System.out.println("⚠️  Day Trading penalty: $" + String.format("%.2f", fee));
        }

     
        portfolio.removeItem(tradable.getSymbol(), quantity);
        portfolio.addFunds(totalRevenue);
        Market.getInstance().updateQuantity(tradable.getSymbol(), quantity);
        
        System.out.println("✅ SELL: " + quantity + " " + tradable.getName() + " at $" + tradable.getPrice());
        return true;
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return String.format("[%s] SELL %d %s at $%.2f", 
            sdf.format(timestamp), quantity, tradable.getName(), tradable.getPrice());
    }
}
