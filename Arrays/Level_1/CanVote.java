package DSA_Java.Arrays.Level_1;
import java.util.*;
public class CanVote{
    public static void canVote(int students[]){
        for(int i=0;i<students.length;i++){
            if(students[i] <= 0){
                System.out.println("Invalid Age!");
            }
            else if( students[i] >= 18){
                System.out.println("The student with the age " + students[i] + " can vote.");
            }
            else{
                System.out.println("The student with the age " + students[i] + " can not vote.");
            }
        }
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int arr[]= new int[10];
        System.out.println("Enter ages of 10 students:");
        for(int i=0;i<10;i++){
            arr[i]= sc.nextInt();
        }
        canVote(arr);
        sc.close();
    }
}