import java.util.ArrayList;
import java.util.HashMap;

public class Restaurant {
    private HashMap<String,Order> orders=new HashMap<>();

    public void addOrder(Order order){
        orders.put(order.getOrderNumber(),order);
    }
    public void removeOrder(String orderNumber){
        orders.remove(orderNumber);
    }
    public Order findOrder(String orderNumber){
        return orders.get(orderNumber);
    }
    public void printAllOrders(){
        if(orders.isEmpty()){
            System.out.println("Замовлень немає");
        }
        else{
            ArrayList<Order> list=new ArrayList<>(orders.values());
            for(Integer i=0;i<list.size();i++) {
                System.out.println(list.get(i));
            }
        }

    }
}
