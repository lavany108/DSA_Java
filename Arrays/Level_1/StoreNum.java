package DSA_Java.Arrays.Level_1;
import java.util.*;

public class StoreNum {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        long arr[]= new long[10];
        int i=0;
        while(true){
            if(i == 10){
                System.out.println("Array is Full!");
                break;
            }
            System.out.print("Enter a number: ");
            long n= sc.nextLong();
            if( n > 0){
                arr[i++] = n;
            }
        }
        System.out.println("Stored numbers:");
        int sum=0;
        for(int j = 0; j < arr.length; j++){
            sum+= arr[j];
        }
        System.out.println(sum);
        sc.close();
    }    
}
