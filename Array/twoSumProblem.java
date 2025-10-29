import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class twoSumProblem {
   public static int[] twoSumHashMap(int[]arr,int target){
    Map<Integer,Integer>map=new HashMap<>();
    for(int i=0;i<arr.length;i++){
        int complement=target-arr[i];
        if(map.containsKey(complement)){
            return new int[]{map.get(complement),i};
        }
        map.put(arr[i],i);
    }
    return new int[]{};
   }
   public static void main(String[] args) {
    int arr1[]={2,7,11,15};
    int target=9;

    int[]result=twoSumHashMap(arr1, target);

    if(result.length==2){
        System.out.println("Pair found at indices : "+result[0]+" and "+result[1]);
        System.out.println("Values: "+arr1[result[0]]+" and "+arr1[result[1]]);
    }else{
        System.out.println("No pair found.");
    }
   }
}
