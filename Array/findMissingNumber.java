//Problem: Given an array containing n distinct numbers taken from the range 0, 1, 2, ..., n, 
//find the one number that is missing from the array.

import java.util.*;
public class findMissingNumber {
    public static int findMisiingNumberInSeries(int arr[]){
        int n=arr.length;
        int expectedSum=n*(n+1)/2;
        int actualSum=0;
        for(int num:arr){
            actualSum+=num;
        }
        return (expectedSum-actualSum);
    }
        public static void main(String[] args) {
        int[] arr1 = {3, 0, 1};
        System.out.println("The missing number is: " + findMisiingNumberInSeries(arr1));
        int[] arr2 = {9, 6, 4, 2, 3, 5, 7, 0, 1};
        System.out.println("The missing number is: " + findMisiingNumberInSeries(arr2));
    }
}
