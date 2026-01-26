package DSA_Java.Arrays.Level_1;
import java.util.*;

public class FizzBuzz {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n= sc.nextInt();
        sc.close();
        String arr[]= new String[n+1];
        if(n <0){
            System.out.println("Invalid Number!");
            return;
        }
        else{
            for(int i=0;i<=n;i++){
                if (i == 0) {
                    arr[i] = "0";
                }
                else if(i % 3 == 0){
                    if(i % 5 == 0){
                        arr[i]= "FizzBuzz";
                    }
                    else{
                        arr[i]= "Fizz";
                    }
                }
                else if(i % 5 == 0){
                    arr[i]= "Buzz";
                }
                else{
                        arr[i] = ""+i;
                    }
            }
        }
        for(int i=0;i<=n;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }    
}
