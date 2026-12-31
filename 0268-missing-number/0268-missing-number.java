class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        // Brute force approach   TC = O(n x m) i.e O(n^2)    SC = O(1)
      /*for(int i=0; i<=n; i++){  //for any number to search in array
        int flag = 0;
            for(int j=0; j<n; i++){  //traverse array to search i
                if(nums[j] == i){
                    flag = 1;
                    break;
                }
            }    
            if(flag == 0){
                return i;
            } 
        }
        return -1;  */


        //Better approach   TC = O(n+n)  SC=O(n)
        //Hashing
      /*int hash[] = new int[n+1];
        for(int i=0; i<n; i++){
            hash[nums[i]] = 1;
        }
        for(int i=0; i<=n; i++){
            if(hash[i] == 0){
                return i;
            }
        }
        return -1; */


        //Optimal approach TC = O(n)  SC=O(1)
     /* int S = (n * (n+1)) / 2;   //sum of n natural numbers
        int sum = 0;

        for(int i=0; i<n; i++){
            sum += nums[i];
        }
        return S-sum;  */


        //optimal with xor operation
        //TC = O(n)  SC=O(1)
        int xor1 = 0;  //for 0 to n numbers
        int xor2 = 0;  //for array elements

        for(int i=0; i<n; i++){
            xor1 = xor1 ^ i+1;
            xor2 = xor2 ^ nums[i];
        }
        return xor1 ^ xor2;
    }
}