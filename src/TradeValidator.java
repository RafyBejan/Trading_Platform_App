import java.util.Calendar;


public abstract class TradeValidator {
   
    public boolean validate(User user, Tradable tradable, int quantity, String orderType) {
        if (!validateTradingHours()) {
            System.out.println("❌ Trading not allowed at this time!");
            return false;
        }
        
        if (!validateFunds(user, tradable, quantity, orderType)) {
            return false;
        }
        
        if (!validateQuantity(tradable, quantity)) {
            return false;
        }
        
        return true;
    }
   
    protected abstract boolean validateTradingHours();

    protected boolean validateFunds(User user, Tradable tradable, int quantity, String orderType) {
        if (orderType.equals("BUY")) {
            double totalCost = tradable.getPrice() * quantity;
            if (user.getPortfolio().getBalance() < totalCost) {
                System.out.println("❌ Insufficient funds! Need: $" + totalCost + ", Have: $" + user.getPortfolio().getBalance());
                return false;
            }
        }
        return true;
    }
    
    protected boolean validateQuantity(Tradable tradable, int quantity) {
        if (quantity <= 0) {
            System.out.println("❌ Quantity must be positive!");
            return false;
        }
        return true;
    }
}
