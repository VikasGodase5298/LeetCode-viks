import java.util.HashSet;
class Solution {
    public int removeDuplicates(int[] nums) {
        int n=nums.length;
        //Brute Force  TC = O(n.logn) + O(n)    SC=O(n)

        // HashSet<Integer> set = new HashSet<>();

        // for(int i=0; i<n; i++){
        //     set.add(nums[i]);
        // }

        // int i = 0;   //1st unique element at index
        // for(int iterator : set){
        //     nums[i] = iterator;
        //     i++;
        // }
        // return i;   //can also return set.size();


        //Optimal Approach  TC=O(n) SC=O(1)
        //Two Pointers approach
        int i=0;
        for(int j=1; j<n; j++){
            if(nums[j] != nums[i]){
                nums[i+1] = nums[j];
                i++;
            }
        }
        return i+1;
    }
}
