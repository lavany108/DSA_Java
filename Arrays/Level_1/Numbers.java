package DSA_Java.Arrays.Level_1;
import java.util.*;
public class Numbers{
    public static void check(int nums[]){
        for(int i=0;i<nums.length;i++){
            if(nums[i] > 0){
                if(nums[i] % 2 == 0){
                    System.out.println(nums[i] + " is Even.");
                }
                else{
                    System.out.println(nums[i] + " is Odd.");
                }
            }
            else if(nums[i] < 0){
                System.out.println(nums[i] + " is Negative.");
            }
            else{
                System.out.println("The entered number is Zero");
            }
        }
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int nums[]= new int[5];
        System.out.println("Enter 5 Numbers: ");
        for(int i=0;i<5;i++){
            nums[i]= sc.nextInt();
        }
        check(nums);
        sc.close();
    }
}