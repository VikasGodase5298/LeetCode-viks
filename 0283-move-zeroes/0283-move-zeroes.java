class Solution {
    public void moveZeroes(int[] nums) {
        int n = nums.length;
        //Brute Force  TC=O(2n)   SC=O(x)
        // int temp[] = new int[n];
        // int j=0;
        // for(int i=0; i<n; i++){
        //     if(nums[i] != 0){
        //         temp[j] = nums[i];
        //         j++;
        //     }
        // }

        // for(int i=0; i<temp.length; i++){
        //     nums[i] = temp[i];
        // }

        // for(int i=temp.length; i<n; i++){
        //     nums[i] = 0;
        // }


        //Optimal Approch (Two pointers)
        //TC = O(n)  SC=O(1)
        int j=-1;
        for(int i=0; i<n; i++){
            if(nums[i] == 0){
                j = i;
                break;
            }
        }

        //no zero elements
        if(j == -1){
            return;
        }

        for(int i=j+1; i<n; i++){
            if(nums[i] != 0){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j++;
            }
        }
    }
}