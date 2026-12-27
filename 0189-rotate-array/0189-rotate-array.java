class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        //for k value greater than length of array (n)
        k = k % n;

        //temp array of k size
        int temp[] = new int[k];
        for(int i=0; i<temp.length; i++){
            temp[i] = nums[n - k + i];
        }

        //shifting of elements toward right by k places
        for(int i=n-k-1; i>=0; i--){
            nums[i+k] = nums[i];
        }

        //temp array to real array begining
        for(int i=0; i<k; i++){
            nums[i] = temp[i];
        }
    }
}