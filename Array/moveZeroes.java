//Given an array, move all the zeroes to the end of it while maintaining the relative order
// of the non-zero elements.

import java.util.Arrays;

public class moveZeroes {
    public static void moveZeroesToEnd(int arr[]){
        if(arr==null ||arr.length==0){
            return;
        }
        int index=0;
        for(int num:arr){
            if(num!=0){
                arr[index]=num;
                index++;
            }
        }
        while(index<arr.length){
            arr[index]=0;
            index++;
        }
    }
    public static void main(String[] args) {
        int[] arr1 = {0, 1, 0, 3, 12};
        System.out.println("Original array: " + Arrays.toString(arr1));
        moveZeroesToEnd(arr1);
        System.out.println("Modified array: " + Arrays.toString(arr1));
    }
}
