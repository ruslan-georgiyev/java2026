import java.util.List;
public class Order {
    private String orderNumber;
    private String customerName;
    private List<String> dishes;

    public Order(String order,String name,List<String> dishes){
        this.orderNumber=order;
        this.customerName=name;
        this.dishes=dishes;
    }
    public String getOrderNumber(){
        return this.orderNumber;
    }
    public String getCustomerName(){
        return this.customerName;
    }
    public List<String> getDishes(){
        return this.dishes;
    }
    public String toStr(){
        return "Замовлення " + this.orderNumber + ", клієнт " + this.customerName + ", страви: " + this.dishes;
    }
}
