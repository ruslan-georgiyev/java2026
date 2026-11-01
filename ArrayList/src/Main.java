import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;
public class Main {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<String>();
        colors.add("Сіробуромаліновий");
        colors.add("Кораловий");
        colors.add("Каштановий");
        System.out.println(colors);
        for(int i = 0; i < colors.size(); i++){
            System.out.println(colors.get(i));
        }
        colors.add(0,"Чорний");
        System.out.println(colors);

        Scanner console = new Scanner(System.in);
        Integer n=console.nextInt();
        if(n<colors.size()){
            System.out.println(colors.get(n));
        }

        colors.set(1,"Білий");
        System.out.println(colors);

        colors.remove(2);
        if(colors.contains("Кораловий")){
            System.out.println("Такий колір є");
        }
        else System.out.println("Такого кольору нема");

        Collections.sort(colors);
        System.out.println(colors);

        ArrayList<String>colors2 = ArrayList<String>colors.clone();
        System.out.println(colors2);

        Collections.reverse(colors2);
        System.out.println(colors2);

        System.out.println(colors.equals(colors2));

        colors2.clear();
        System.out.println(colors2);

        System.out.println(colors2.isEmpty());

        colors.ensureCapacity(20);
        System.out.println(colors2);
        colors2.trimToSize();
        System.out.println(colors2);


    }
}
