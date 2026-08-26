package org.example;

import java.util.ArrayList;
import java.util.List;

public class Order {
    int orderId;
    String customerName;
    List<CartItem> items;
    double total;
     Order_Status S_order;

    public Order(int orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.items=new ArrayList<>();
        this.total = 0.0;
        S_order = Order_Status.Pending;
    }

    public void addItem(CartItem C){
        for(CartItem c:items){
            if(c.getProduct().getId()==C.getProduct().getId()){
                c.setQuantity(c.getQuantity()+C.getQuantity());
                calculateTotal();
                return;
            }

        }
        items.add(C);
        calculateTotal();
    }
    public void removeItem(CartItem C){
        items.remove(C);
        calculateTotal();
    }
    public double calculateTotal(){
         total=0.0;
        for (CartItem item:items){
            total+=item.calculateSubtotal();
        }
        return total;

    }
    public void update_Status(Order_Status S){
        this.S_order=S;
    }

    public void displayOrder() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Status: " + S_order);

        System.out.println("Items:");

        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i));
        }

        System.out.println("Total: " + total);
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public double getTotal() {
        return total;
    }

    public Order_Status getS_order() {
        return S_order;
    }
}
