package DSA_Java.Arrays.Level_1;
import java.util.*;
public class OddEven {
    public static void printOddEven(int num){
        if(num < 1){
            System.out.println("Not a Natural Number! ");
            return;
        }
        int j=0;
        int k=0;
        int odd[]= new int[num];
        int even[]= new int[num];
        for(int i=1;i<=num;i++){
            if(i %2 ==0){
                even[j]= i;
                j++;
            }
            else{
                odd[k]=i;
                k++;
            }
        }
        for(int i=0;i<j;i++){
            System.out.print(even[i] + " ");
        }
        System.out.println();
        for(int i=0;i<k;i++){
            System.out.print(odd[i] + " ");
        }
        System.out.println();
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int num= sc.nextInt();
        printOddEven(num);
        sc.close();
    }
}
