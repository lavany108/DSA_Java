package DSA_Java.Searching;

public class LinearSearch {
    public static int linear_search(int numbers[], int key){
        for(int i=0;i<numbers.length;i++){
            if(numbers[i] == key){
                return i;
            }
        }
        return -1;
    }
    public static void main(String args[]){
        int numbers[]= {1,2,4,6,8,13};
        int key= 90;
        int index= linear_search(numbers,key);
        if(index == -1){
            System.out.println("Not Found");
        }
        else{
            System.out.println("Key at index= " + index);
        }
    }
}
