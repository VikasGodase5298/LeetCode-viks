class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        //for k value greater than length of array (n)
        k = k % n;

        //Brute force  TC=O(n)  SC=O(k)
        // //temp array of k size
        // int temp[] = new int[k];
        // for(int i=0; i<temp.length; i++){
        //     temp[i] = nums[n - k + i];
        // }

        // //shifting of elements toward right by k places
        // for(int i=n-k-1; i>=0; i--){
        //     nums[i+k] = nums[i];
        // }

        // //temp array to real array begining
        // for(int i=0; i<k; i++){
        //     nums[i] = temp[i];
        // }

        //Optimal approach TC=O(2n)  SC=O(1)
        reverse(nums, 0, n-1);
        reverse(nums, 0, k-1);
        reverse(nums, k, n-1);
    }

    public void reverse(int nums[], int start, int end){
        while(start < end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;

            start++;
            end--;
        }
    }
}