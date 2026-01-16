
public abstract class TradableDecorator extends Tradable {
    protected Tradable decoratedTradable;  

    public TradableDecorator(Tradable tradable) {
        super(tradable.getSymbol(), tradable.getName(), tradable.getPrice());
        this.decoratedTradable = tradable;
    }

    @Override
    public String getSymbol() {
        return decoratedTradable.getSymbol();
    }

    @Override
    public String getName() {
        return decoratedTradable.getName();
    }

    @Override
    public double getPrice() {
        return decoratedTradable.getPrice();
    }

    @Override
    public void setPrice(double price) {
        decoratedTradable.setPrice(price);
    }

    @Override
    public String getType() {
        return decoratedTradable.getType();
    }
}
