
public class AutoTrader implements Observer {
    private User user;
    private Broker broker;
    private double buyThreshold;
    private double sellThreshold;
    private String symbol;

    public AutoTrader(User user, Broker broker, String symbol, double buyThreshold, double sellThreshold) {
        this.user = user;
        this.broker = broker;
        this.symbol = symbol;
        this.buyThreshold = buyThreshold;
        this.sellThreshold = sellThreshold;
    }

    @Override
    public void update(Tradable tradable) {
        if (!tradable.getSymbol().equals(symbol)) return;

        if (tradable.getPrice() < buyThreshold) {
            System.out.println("🤖 AutoTrader: Buying " + tradable.getName() + " at $" + tradable.getPrice());
            broker.placeOrder(new BuyOrder(user, tradable, 1, new DayTradingStrategy()));
     
        } else if (tradable.getPrice() > sellThreshold) {
            
            PortfolioItem item = user.getPortfolio().getItem(symbol);
            if (item != null && item.getQuantity() > 0) {
                System.out.println("🤖 AutoTrader: Selling " + tradable.getName() + " at $" + tradable.getPrice());
                broker.placeOrder(new SellOrder(user, tradable, 1));
            }
        }
    }
}
