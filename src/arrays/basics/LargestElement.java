package arrays.basics;

/** Example 1:
 Input:
 arr[] = {2, 5, 1, 3, 0}
 Output:
 5
 Explanation:

 5 is the largest element in the array.

 Example 2:
 Input:
 arr[] = {8, 10, 5, 7, 9}
 Output:
 10
 Explanation:

 10 is the largest element in the array. */
public class LargestElement {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int max = arr[0];
        for (int i = 0; i <= arr.length - 1; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.print(max);
    }
}
