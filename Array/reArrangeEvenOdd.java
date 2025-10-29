import java.util.Arrays;
public class reArrangeEvenOdd {
    public static void rearrangeEvenOdd(int[]arr){
        if(arr==null || arr.length==0){
            return;
        }
        int left=0;
        int right=arr.length-1;
        while(left<right){
            while(left<right && arr[left]%2==0){
                left++;
            }
            while(left<right && arr[right]%2!=0){
                right--;
            }
            if(left<right){
                int temp=arr[left];
                arr[left]=arr[right];
                arr[right]=temp;
                left++;
                right--;
            }
        }
    }
    public static void main(String[] args) {
         int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        System.out.println("Original array: " + Arrays.toString(arr));
        rearrangeEvenOdd(arr);
        System.out.println("Rearranged array: " + Arrays.toString(arr));
    }
}
