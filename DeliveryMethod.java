import java.util.Date;

public interface DeliveryMethod {
    double calculateFee(PurchaseOrder order);
    Date estimatedArrival(PurchaseOrder order);
}
