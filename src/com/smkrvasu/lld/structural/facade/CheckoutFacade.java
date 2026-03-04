package com.smkrvasu.lld.structural.facade;

public class CheckoutFacade {
    private InventoryService inventory;
    private PaymentService payment;
    private NotificationService notification;
    private ShippingService shipping;

    public CheckoutFacade() {
        this.inventory = new InventoryService();
        this.payment = new PaymentService();
        this.notification = new NotificationService();
        this.shipping = new ShippingService();
    }

    public void checkout(String user, String product, int quantity, double amount, String address) {
        if (inventory.checkStock(product, quantity)) {
            payment.pay(user, amount);
            inventory.updateStock(product, quantity);
            notification.notify(user, "Order confirmed!");
            shipping.ship(product, address);
        } else
            System.out.println("Out of stock");
    }
}
