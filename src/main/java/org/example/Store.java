package org.example;
import java.util.*;
import java.util.concurrent.LinkedTransferQueue;

public class Store {
   private List<Product> products;
    private Map<Integer,Product> productsById;
    private Map<Integer, Order> orders;

    private Set<String>categories;
   private  Queue<Order> shippingQueue;
    private Map<Integer, Order> deliveredOrders;
    private List<Review> reviews ;

    public Store() {
        products = new ArrayList<>();
        productsById = new HashMap<>();
        orders = new HashMap<>();
        categories = new HashSet<>();
        shippingQueue = new ArrayDeque<>();
        deliveredOrders = new LinkedHashMap<>();
        reviews = new ArrayList<>();
    }

    public void AddProduct(Product p){
        Product p1=findProduct(p.getId());
        if(p1 ==null) {
            products.add(p);
            productsById.put(p.getId(),p);
            categories.add(p.getCategory());
            System.out.print("product is added  ");

        }
        else{
            System.out.print("the id is exist ");
        }
    }
    public Product findProduct(int id) {
        return productsById.get(id);
    }
    public Order findOrder(int id) {
        return orders.get(id);
    }
    public void removeProduct(int id) {
        if (findProduct(id) == null) {
            System.out.println("Product does not exist.");
            return;
        }


        deleteProductEverywhere(id);
        System.out.println("Product is removed successfully.");
    }
    private void deleteProductEverywhere(int id) {
        Product product = productsById.get(id);

        products.remove(product);
        productsById.remove(id);
    }
    public void DisplayProducts(){
        if(products.isEmpty()){
                System.out.println("there is no products its empty ");
        }
        for (Product p:products){
            System.out.println(p);
        }
    }
    public void ShowCategories(){
        for (String C:categories){
            System.out.println(C);
        }
    }

    public void displayProductsByPrice() {

        List<Product> sortedProducts = new ArrayList<>(products);

        Collections.sort(sortedProducts);

        for (Product p : sortedProducts) {
            System.out.println(p);
        }
    }
    public void CreateOrder(int id,String c_name){
        if(findOrder(id)==null){
            Order o=new Order(id,c_name);
            orders.put(id,o);
            System.out.println("the order is created");
        }
        else{
            System.out.println("the order id is exist");
        }

    }
    public void AddItem(int o_id,int p_id,int quantity){
        if(findOrder(o_id)==null){
            System.out.println("the order don't exist ");
           return;
        }
        Order o=orders.get(o_id);
        if(findProduct(p_id)==null){
            System.out.println("the product don't exist ");
            return;
        }
        Product p=productsById.get(p_id);


        if(o.getS_order()==Order_Status.Shipped||o.getS_order()==Order_Status.Cancelled||o.getS_order()==Order_Status.Delivered){
            System.out.println("the status should be pending");
            return;
        }
        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }


        CartItem c=new CartItem(p,quantity);
        o.addItem(c);
        System.out.println("item is added");


    }
    public void RemoveItem(int o_id, int product_id){

        Order o = findOrder(o_id);

        if(o == null){
            System.out.println("Order does not exist.");
            return;
        }

        if(o.getS_order() == Order_Status.Shipped ||
                o.getS_order() == Order_Status.Delivered ||
                o.getS_order() == Order_Status.Cancelled){

            System.out.println("Order cannot be modified.");
            return;
        }

        for(CartItem c : o.getItems()){

            if(c.getProduct().getId() == product_id){

                o.removeItem(c);
                System.out.println("item is removed from  order.");
                return;
            }
        }

        System.out.println("Product is not in this order.");
    }
    public void DisplayOrder (Order o){
        o.displayOrder();

    }
    public void AddShipping(int o_id){

        Order o = findOrder(o_id);

        if(o == null){
            System.out.println("Order does not exist.");
            return;
        }

        if(o.getS_order() != Order_Status.Pending){
            System.out.println("Only pending orders can be added to shipping.");
            return;
        }

        if(o.getItems().isEmpty()){
            System.out.println("Cannot ship an empty order.");
            return;
        }

        if(shippingQueue.contains(o)){
            System.out.println("Order is already in shipping list.");
            return;
        }

        shippingQueue.offer(o);
        o.update_Status(Order_Status.Shipped);
        System.out.println("Order now in shipping list.");
    }
    public void ShipNextOrder(){
        if(shippingQueue.isEmpty()){
            System.out.println("can't ship , it's empty");
            return;
        }
        Order o=shippingQueue.peek();
        if(o.getItems().isEmpty()){
            System.out.println("This order has no items and cannot be shipped.");
            return;
        }

        shippingQueue.poll();
        o.update_Status(Order_Status.Delivered);
        deliveredOrders.put(o.getOrderId(), o);
        System.out.println("This order now is delivered.");
    }

    public void CancelOrder(int o_id){
        Order o=findOrder(o_id);
        if(o==null){
            System.out.println(" order not exist .");
            return;
        }
        if(o.getS_order()==Order_Status.Cancelled||o.getS_order()==Order_Status.Delivered){
            System.out.println(" order is Cancelled or Delivered so can't cancel it.");
            return;
        }

        if (o.getS_order() == Order_Status.Shipped) {
            shippingQueue.remove(o);
        }
        o.update_Status(Order_Status.Cancelled);

    }
    public void AddReview(int product_id,String customer_name,String comment){
        if(findProduct(product_id)==null){
            System.out.println("the product don't exist");
            return;
        }
        Review r=new Review(product_id,customer_name,comment);
        reviews.add(r);
    }
    public void ShowReviews(int product_id){
        if(findProduct(product_id)==null){
            System.out.println("the product don't exist");
            return;
        }
        for(Review r:reviews){
            if(r.getProductId()==product_id){
                System.out.println(r);
            }
        }

    }


    public void RemoveOut_of_Stock(){
        Iterator<Product> iterator = products.iterator();
        while(iterator.hasNext()){
            Product p=iterator.next();
            if (p.getStockQuantity() == 0) {
                iterator.remove();
                productsById.remove(p.getId());
            }
        }
    }


    public void displayOrdersByTotal() {

        Comparator<Order> byTotal = new Comparator<Order>() {
            @Override
            public int compare(Order o1, Order o2) {
                return Double.compare(o1.getTotal(), o2.getTotal());
            }
        };

        List<Order> sortedOrders = new ArrayList<>(orders.values());

        sortedOrders.sort(byTotal);

        for (Order o : sortedOrders) {
            o.displayOrder();
        }
    }




}
