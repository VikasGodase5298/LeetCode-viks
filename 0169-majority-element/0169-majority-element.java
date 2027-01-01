import java.util.HashMap;
import java.util.Map;
import java.util.*;
class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;

        //Brute Force  TC=O(n^2)  SC=O(1)
       /*   for(int i=0; i<n; i++){
            int count=0;
            for(int j=0; j<n; j++){
                if(nums[j] == nums[i]){
                    count++;
                }
            }
            if(count > n/2){
            return nums[i];
            }
        }
        return -1;  */

        
        //Optimal Approach
        //TC = O(n)  SC=O(n)
     /* HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<n; i++){
            map.put(nums[i],map.getOrDefault(nums[i], 0) + 1);

            if(map.get(nums[i]) > n/2){
                return nums[i];
            }
        }
        return -1;  */


        //Optimal Approach  Moores Voting Algorithm
        //TC = O(n)+O(n)  second O(n)  is just to verify that it is greater than n/2
        //SC = O(1)
        int cnt=0;
        int el = 0;
        for(int i=0; i<n; i++){
            if(cnt == 0){
                cnt = 1;
                el = nums[i];
            } else if(nums[i] == el) {
                cnt++;
            } else {
                cnt--;
            }
        }
        
        int counter=0;
        for(int i=0; i<n; i++){
            if(nums[i] == el){
                counter++;
            }
            if(counter > n/2){
                return el;
            }
        }
        return -1;
    }
}