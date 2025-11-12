import java.util.Calendar;
import java.util.Date;

public class ExpressDelivery implements DeliveryMethod {
    @Override
    public double calculateFee(PurchaseOrder order) {
        double weight = order.totalWeight();
        return weight * 4.0;
    }

    @Override
    public Date estimatedArrival(PurchaseOrder order) {
        Calendar c = Calendar.getInstance();
        c.add(Calendar.DATE, 1);
        return c.getTime();
    }
}
