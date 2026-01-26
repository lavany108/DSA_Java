package DSA_Java.Arrays.Level_2;
import java.util.*;
public class ReverseNum {
    public static void reverse(int num){
        int count=0;
        int n= num;
        while(n>0){
        //    int rem= num%10;
           count++;
           n=n/10;
        }
        int arr[]= new int[count];
        int i=0;
        while(num>0){
           int rem= num%10;
        //    System.out.print(rem + " ");
           arr[i++]= rem;
           num=num/10;
        }
        for(int j=0;j<arr.length;j++){
            System.out.print(arr[j] + " ");
        }
        System.out.println();
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num= sc.nextInt();
        reverse(num);
        sc.close();
    }
}
