package eolymp4817;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        while(console.hasNext()){
            double n=console.nextDouble();
            double m=console.nextDouble();
            System.out.println(2*(n+m) + " " + (m*n));
        }
    }
}
