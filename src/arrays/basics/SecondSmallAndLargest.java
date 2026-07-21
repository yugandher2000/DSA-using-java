/**
 * Example 1:
Input:
 [1, 2, 4, 7, 7, 5]  
Output:
  
Second Smallest : 2  
Second Largest : 5  
Explanation:
  The elements are sorted as 1, 2, 4, 5, 7, 7.  
Hence, the second smallest element is 2, and the second largest element is 5.

Example 2:
Input:
 [1]  
Output:
  
Second Smallest : -1  
Second Largest : -1  
Explanation:
  Since there is only one element in the array, it is both the largest and smallest element.  
Therefore, there is no second smallest or second largest element present.
 * */
import java.util.*;
class SecondSmallAndLargest {
    public static void main(String[] args) {
        System.out.println("Start small. Ship something.");
        int[] arr = {1, 2, 4, 7, 7, 5};
        int small = Integer.MAX_VALUE;
        int secondSmall = Integer.MAX_VALUE;
        int large = Integer.MIN_VALUE;
        int secondLarge = Integer.MIN_VALUE;
        for(int i = 0;i<arr.length;i++){
            small = Math.min(small,arr[i]);
            large = Math.max(large,arr[i]);
        }
        //  System.out.println("small = "+ small);
        //  System.out.println("Large = "+ large);
        for(int i = 0;i<arr.length;i++){
            if(arr[i]<secondSmall && arr[i]!=small){
                secondSmall = arr[i];
        }
        if(arr[i]>secondLarge && arr[i]!=large ){
            secondLarge = arr[i];
        }
    }
     System.out.println("secondSmall = "+ secondSmall);
     System.out.println("secondLarge = "+ secondLarge);
}
}
