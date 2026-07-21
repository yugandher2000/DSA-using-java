/**
Example 1:
Input:
 nums = [1, 2, 3, 4, 5]  
Output:
 [2, 3, 4, 5, 1]  
Explanation:
 Initially, nums = [1, 2, 3, 4, 5]  
Rotating once to the left results in nums = [2, 3, 4, 5, 1].

Example 2:
Input:
 nums = [-1, 0, 3, 6]  
Output:
 [0, 3, 6, -1]  
Explanation:
 Initially, nums = [-1, 0, 3, 6]  
Rotating once to the left results in nums = [0, 3, 6, -1].
 */
class ArrayRotateByOne {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 6, 7, 5}; //Output:  2, 4, 6, 7, 5, 1
        int temp = arr[0];
        for(int i = 1;i<arr.length;i++){
            arr[i-1] = arr[i];
        }
        arr[arr.length-1] = temp;
        for(int i = 0;i <arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    }
}
