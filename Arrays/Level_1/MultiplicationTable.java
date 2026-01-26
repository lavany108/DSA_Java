package DSA_Java.Arrays.Level_1;
import java.util.*;
public class MultiplicationTable{
    public static void table(int num){
        int table[]= new int[10];
        int j=1;
        for(int i=0;i<10;i++){
            table[i]= num*j;
            j++;
        }
        int k=1;
        for(int i=0;i<table.length;i++){
            System.out.print(num + " * " + k + " = " + table[i]);
            System.out.println();
            k++;
        }   
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int number= sc.nextInt();
        table(number);
        sc.close();
    }
}