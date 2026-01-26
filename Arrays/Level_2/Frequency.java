package DSA_Java.Arrays.Level_2;
import java.util.*;

public class Frequency {
    public static void frequency(int num){
        int count=0;
        int n= num;
        while(n>0){
            count++;
            n=n/10;
        }   
        int arr[]= new int[count];
        int i=0;
        while(num>0){
            int rem= num%10;
            arr[i++]= rem;
            num/=10;
        }      
        int max=Integer.MIN_VALUE;
        for(int j=0;j<arr.length;j++){
            max=Math.max(max,arr[j]);
        }
        int freq[] = new int[max+1];
        for(int k=0;k<arr.length;k++){
            freq[arr[k]]++;
        }
        for(int l=0;l<freq.length;l++){
            System.out.println(freq[l]);
        }
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num= sc.nextInt();
        frequency(num);
        sc.close();
    }
}
