package eolymp8954;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n=scanner.nextInt();
        int[] array=new int[n];
        for(int i=0;i<n;i++){
            array[i]=scanner.nextInt();
        }
        int[] temp=new int[n];
        int j=0;
        for(int i=n-1;i>=0;i--){
            temp[i]=array[j];
            j++;
        }
        array=temp;
        for(int i=0;i<n;i++){
            System.out.print(array[i]+" ");
        }
    }
}
