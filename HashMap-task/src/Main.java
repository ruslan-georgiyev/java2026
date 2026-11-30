import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        Restaurant restaurant = new Restaurant();

        ArrayList<String> dishes1 = new ArrayList<>();
        dishes1.add("Борщ");
        dishes1.add("Сало");
        restaurant.addOrder(new Order("1", "Руслан", dishes1));

        ArrayList<String> dishes2 = new ArrayList<>();
        dishes2.add("Піца");
        dishes2.add("Салат");
        dishes2.add("Сік");
        restaurant.addOrder(new Order("1","Вася",dishes2));

        restaurant.printAllOrders();
        restaurant.findOrder("2");
        restaurant.removeOrder("1");
        restaurant.printAllOrders();
    }
}
