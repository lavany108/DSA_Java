package DSA_Java.Sorting;

public class InsertionSort{
    public static void insertion_sort(int nums[]){
        for(int i = 1;i<nums.length;i++){
            int curr= nums[i];
            int prev= i-1;
            while(prev>=0 && nums[prev]>curr){
                nums[prev+1]= nums[prev];
                prev--;
            }
            nums[prev+1]= curr;
        }
    }
    public static void printArray(int nums[]){
        for(int i=0;i<nums.length;i++){
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }
    public static void main(String args[]){
        int nums[]= {7,4,1,5,3};
        insertion_sort(nums);
        printArray(nums);
    }
}
