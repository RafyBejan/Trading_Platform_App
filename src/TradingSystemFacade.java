import java.util.Map;


public class TradingSystemFacade {
    private Market market;
    private UserManager userManager;
    private Broker broker;

    public TradingSystemFacade() {
        market = Market.getInstance();
        userManager = UserManager.getInstance();
        broker = new Broker();
        initializeMarket();
    }

    private void initializeMarket() {
        
        market.addTradable(TradableFactory.createTradable("stock", "AAPL", "Apple", 150.0), 1000);
        market.addTradable(TradableFactory.createTradable("stock", "MSFT", "Microsoft", 300.0), 800);
        market.addTradable(TradableFactory.createTradable("stock", "GOOGL", "Google", 2800.0), 500);
        market.addTradable(TradableFactory.createTradable("stock", "TSLA", "Tesla", 200.0), 600);
        
        
        market.addTradable(TradableFactory.createTradable("crypto", "BTC", "Bitcoin", 45000.0), 100);
        market.addTradable(TradableFactory.createTradable("crypto", "ETH", "Ethereum", 2500.0), 500);
        market.addTradable(TradableFactory.createTradable("crypto", "DOGE", "Dogecoin", 0.25), 100000);
    }

    public void registerUser(String username, String password) {
        userManager.register(username, password);
    }

    public boolean loginUser(String username, String password) {
        return userManager.login(username, password);
    }

    public void logoutUser() {
        userManager.logout();
    }

    public User getCurrentUser() {
        return userManager.getCurrentUser();
    }

    public void buy(String symbol, int quantity, String strategyType) {
        User user = getCurrentUser();
        if (user == null) {
            System.out.println("❌ Please login first!");
            return;
        }
        
        Tradable t = market.getTradable(symbol);
        if (t == null) {
            System.out.println("❌ Item not found!");
            return;
        }
        
        TradingStrategy strategy;
        if (strategyType.equalsIgnoreCase("day")) {
            strategy = new DayTradingStrategy();
        } else {
            strategy = new LongTermStrategy();
        }
        
        broker.placeOrder(new BuyOrder(user, t, quantity, strategy));
    }

    public void sell(String symbol, int quantity) {
        User user = getCurrentUser();
        if (user == null) {
            System.out.println("❌ Please login first!");
            return;
        }
        
        Tradable t = market.getTradable(symbol);
        if (t == null) {
            System.out.println("❌ Item not found!");
            return;
        }
        
        broker.placeOrder(new SellOrder(user, t, quantity));
    }

    public void printMarket() {
        System.out.println("\n═══════════════ MARKET ═══════════════");
        for (Map.Entry<String, Tradable> entry : market.getAllTradables().entrySet()) {
            System.out.println(entry.getValue() + " | Available: " + market.getQuantity(entry.getKey()));
        }
        System.out.println("═════════════════════════════════════\n");
    }

    public void printPortfolio() {
        User user = getCurrentUser();
        if (user == null) {
            System.out.println("❌ Please login first!");
            return;
        }
        
        System.out.println("\n═══════════ PORTFOLIO: " + user.getUsername() + " ═══════════");
        System.out.println("💰 Balance: $" + String.format("%.2f", user.getPortfolio().getBalance()));
        System.out.println("\nHoldings:");
        
        if (user.getPortfolio().getItems().isEmpty()) {
            System.out.println("  (empty)");
        } else {
            for (PortfolioItem item : user.getPortfolio().getItems().values()) {
                System.out.println("  • " + item.getTradable().getName() + " (" + item.getTradable().getSymbol() + "): " 
                    + item.getQuantity() + " units | Strategy: " + item.getStrategy().getStrategyName());
            }
        }
        System.out.println("═════════════════════════════════════\n");
    }

    public void printHistory() {
        System.out.println("\n═══════════ TRANSACTION HISTORY ═══════════");
        if (broker.getHistory().isEmpty()) {
            System.out.println("  (no transactions yet)");
        } else {
            for (Order order : broker.getHistory()) {
                System.out.println("  " + order);
            }
        }
        System.out.println("═══════════════════════════════════════════\n");
    }

    public void setAutoTrading(String symbol, double buyAt, double sellAt) {
        User user = getCurrentUser();
        if (user == null) {
            System.out.println("❌ Please login first!");
            return;
        }
        
        AutoTrader auto = new AutoTrader(user, broker, symbol, buyAt, sellAt);
        market.addObserver(auto);
        market.addObserver(user.getPortfolio());
        System.out.println("✅ Auto trading set for " + symbol + " (Buy < $" + buyAt + ", Sell > $" + sellAt + ")");
    }

    public void simulatePriceChange(String symbol, double newPrice) {
        market.updatePrice(symbol, newPrice);
        System.out.println("✅ Price updated: " + symbol + " = $" + newPrice);
    }
}
