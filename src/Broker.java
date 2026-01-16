import java.util.ArrayList;
import java.util.List;

public class Broker {
    private List<Order> history;

    public Broker() {
        history = new ArrayList<>();
    }

    public void placeOrder(Order order) {
        if (order.execute()) {
            history.add(order);
        }
    }

    public List<Order> getHistory() {
        return history;
    }
}
