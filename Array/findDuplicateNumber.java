//Problem : You have an array of n + 1 numbers, where each number is between 1 and n.
//You need to find the duplicate number.
//use Floyd’s Tortoise and Hare algorithm:



import java.util.*;
public class findDuplicateNumber {
 public static int findDuplicateNum(int[] nums) {
        // Phase 1: Find the intersection point in the cycle
        int slow = nums[0];
        int fast = nums[0];
        
        do {
            slow = nums[slow];      // Move one step
            fast = nums[nums[fast]]; // Move two steps
        } while (slow != fast);

        // Phase 2: Find the entrance of the cycle
        slow = nums[0]; // Reset slow pointer to the start
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        return fast; // or slow, as they both point to the duplicate
    }

    public static void main(String[] args) {
        int[] myArray = {1, 3, 4, 2, 2};
        System.out.println("The duplicate number is: " + findDuplicateNum(myArray)); // Output: 2

        int[] anotherArray = {3, 1, 3, 4, 2};
        System.out.println("The duplicate number is: " + findDuplicateNum(anotherArray)); // Output: 3
    }
}
