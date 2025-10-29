import java.util.*;

public class reverseArray {
    public static void reverseArrayy(int arr[]){
        if(arr==null || arr.length<=1){
            return;
        }

        int left=0;
        int right=arr.length-1;
        while(left<right){
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;

            left++;
            right--;
        }
    }
    public static void main(String[] args) {
        int arr1[]={1,2,3,4,5,6};
        System.out.println("Original Array : "+Arrays.toString(arr1));
        reverseArrayy(arr1);
        System.out.println("Reversed Array : "+Arrays.toString(arr1));

        
    }
}
