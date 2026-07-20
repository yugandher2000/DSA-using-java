package arrays.basics;

/**
 * Example 1:
 * Input: N = 5, array[] = {1,2,3,4,5}
 * Output: True.
 * Explanation: The given array is sorted i.e Every element in the array is smaller than or equals to its next values, So the answer is True.
 *
 * Example 2:
 * Input: N = 5, array[] = {5,4,6,7,8}
 * Output: False.
 * Explanation: The given array is Not sorted i.e Every element in the array is not smaller than or equal to its next values, So the answer is False.
 * Here element 5 is not smaller than or equal to its future elements.
 */
public class IsSortedArray {
    public static void main(String[] args) {
        int[] arr = {5,4,6,7,8};
        int n = arr.length;
        if(isSorted(arr, n)){
            System.out.println("True");
        }else{
            System.out.println("False");
        }
    }
    private static boolean isSorted(int[] arr, int n){
        for(int i = 1;i<n;i++){
            if(arr[i] < arr[i-1]){
                return false;
            }
        }
        return true;
    }
}
