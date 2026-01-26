package DSA_Java.Arrays.Level_1;
import java.util.*;
public class Two_D_Array {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int m= sc.nextInt();
        System.out.print("Enter number of columns: ");
        int n= sc.nextInt();
        int arr[][] = new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                arr[i][j]= sc.nextInt();
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr[i][j]+ " ");
            }
            System.out.println();
        }
        System.out.println();
        int arr1[]= new int[m*n]; 
        int k=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                arr1[k++]= arr[i][j];
            }
        }
        for(int i=0;i<arr1.length;i++){
            System.out.print(arr1[i]+ " ");
        }
        System.out.println();
        sc.close();
    }
}
