package DSA_Java.Arrays.Level_2;
import java.util.*;

public class Largest_SecondLargest{
    public static void find(int arr[]){
        int largest= Integer.MIN_VALUE;
        int second_largest= Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i] > largest){
                second_largest= largest;
                largest= arr[i];
            }
            else if(arr[i] > second_largest && arr[i] != largest){
                second_largest= arr[i];
            }
        }
        if (second_largest == Integer.MIN_VALUE) {
            System.out.println("Largest: " + largest);
            System.out.println("Second Largest does not exist");
        } else {
            System.out.println("Largest: " + largest);
            System.out.println("Second Largest: " + second_largest);
        }
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter length of Array: ");
        int n= sc.nextInt();
        int arr[]= new int[n];
        for(int i=0;i<n;i++){
            arr[i]= sc.nextInt();
        }
        find(arr);
        sc.close();
    }
}