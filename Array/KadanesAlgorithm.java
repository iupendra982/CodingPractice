//Kadane’s Algorithm – Maximum Subarray Sum
//Problem: Find the contiguous subarray within an array which has the largest sum.


public class KadanesAlgorithm {
    public static int maxSubArraySum(int arr[]){
        if(arr==null||arr.length==0){
            return 0;
        }

        int maxSum=arr[0];
        int currentSum=arr[0];

        for(int num:arr){
            currentSum+=num;

            if(currentSum>maxSum){
                maxSum=currentSum;
            }

            if(currentSum<0){
                currentSum=0;
            }
        }
        return maxSum;
    }
    public static void main(String[] args) {
    int[] arr1 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
    System.out.println("Maximum sub array sum : "+maxSubArraySum(arr1));
    }
}
