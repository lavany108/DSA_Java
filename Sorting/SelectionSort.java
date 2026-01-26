package DSA_Java.Sorting;
public class SelectionSort{
    public static void selection_sort(int nums[]){
        for(int i=0;i<nums.length-1;i++){
            int minPos=i;
            for(int j=i+1;j<nums.length;j++){
                if(nums[j] < nums[minPos]){
                    minPos=j;
                }
            }
            int temp= nums[i];
            nums[i]= nums[minPos];
            nums[minPos]=temp;
        }
    }
    public static void printArray(int nums[]){
        for(int i=0;i<nums.length;i++){
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }
    public static void main(String args[]){
        int nums[]= {5,4,1,3,2};
        selection_sort(nums);
        printArray(nums);
    }
}
