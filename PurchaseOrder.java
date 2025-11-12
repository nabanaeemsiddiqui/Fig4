import java.util.ArrayList;
import java.util.List;
import java.util.Date;

public class PurchaseOrder {
    private List<Double> itemWeights = new ArrayList<>();
    private DeliveryMethod method;

    public PurchaseOrder(DeliveryMethod method) {
        this.method = method;
    }

    public void addItemWeight(double kg, double unitPrice) {
        itemWeights.add(kg);
    }

    public double totalWeight() {
        double sum = 0;
        for (double w : itemWeights) sum += w;
        return sum;
    }

    public double totalPrice() {
        return totalWeight() * 10;
    }

    public void setDeliveryMethod(DeliveryMethod method) {
        this.method = method;
    }

    public double deliveryFee() {
        return method.calculateFee(this);
    }

    public Date arrivalEstimate() {
        return method.estimatedArrival(this);
    }
}
