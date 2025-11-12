public class App {
    public static void main(String[] args) {
        PurchaseOrder order = new PurchaseOrder(new RoadDelivery());
        order.addItemWeight(2, 10);
        order.addItemWeight(5, 10);

        System.out.println("Road Delivery:");
        System.out.println("Weight: " + order.totalWeight() + " kg");
        System.out.println("Delivery Fee: $" + order.deliveryFee());
        System.out.println("Arrival: " + order.arrivalEstimate());

        System.out.println("-----");

        order.setDeliveryMethod(new ExpressDelivery());
        System.out.println("Express Delivery:");
        System.out.println("Weight: " + order.totalWeight() + " kg");
        System.out.println("Delivery Fee: $" + order.deliveryFee());
        System.out.println("Arrival: " + order.arrivalEstimate());
    }
}
