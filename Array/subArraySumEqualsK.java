//Problem: Given an array of integers nums and an integer k, find the total number of 
//continuous subarrays whose sum equals k.

import java.util.*;
public class subArraySumEqualsK {
    public static int subArraySum(int arr[],int k){
        int count=0;
        int currentSum=0;
        Map<Integer,Integer>sumFreq=new HashMap<>();
        sumFreq.put(0,1);
        for(int num:arr){
            currentSum+=num;

            if(sumFreq.containsKey(currentSum-k)){
                count+=sumFreq.get(currentSum-k);
            }
            sumFreq.put(currentSum,sumFreq.getOrDefault(currentSum,0)+1);
        }
        return count;
    }
    public static void main(String[] args) {
    int[] nums = {1, 1, 1};
    int k = 2;
    System.out.println("Total Subarrays with sum = " + k + ": " + subArraySum(nums, k));
    }
}
