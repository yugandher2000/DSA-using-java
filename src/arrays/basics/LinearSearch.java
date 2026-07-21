/**
 * Example 1:
Input:
 arr[] = 1, 2, 4, 7, 7, 5, num = 4  
Output:
 2  `
Explanation:
 3 is present at the 2nd index of the array.

Example 2:
Input:
 arr[] = 5 4 3 2 1, num = 5  
Output:
 0  
Explanation:
 5 is present at the 0th index of the array.
 */
class LinearSearch {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 6, 7, 5};
        int target = 15;
        int index = -1;
        for(int i = 0;i<arr.length;i++){
            if(arr[i] == target){
                index = i;
            }
        }
        System.out.println(target + " found at index " + index);
        
    }
}
