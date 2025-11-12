import java.util.Calendar;
import java.util.Date;

public class RoadDelivery implements DeliveryMethod {
    @Override
    public double calculateFee(PurchaseOrder order) {
        double price = order.totalPrice();
        if (price >= 150) return 0;
        double weight = order.totalWeight();
        return Math.max(12, weight * 1.2);
    }

    @Override
    public Date estimatedArrival(PurchaseOrder order) {
        Calendar c = Calendar.getInstance();
        c.add(Calendar.DATE, 6);
        return c.getTime();
    }
}
