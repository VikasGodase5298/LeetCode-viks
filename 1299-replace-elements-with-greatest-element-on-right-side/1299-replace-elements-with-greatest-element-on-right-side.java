class Solution {
    public int[] replaceElements(int[] arr) {
        //TC = O(n)  SC=O(1)
        int n=arr.length;
        int maxi=arr[n-1];

        for(int i=n-2; i>=0; i--){
            if(arr[i] > maxi){
                int curr = arr[i];
                arr[i] = maxi;
                maxi = Math.max(maxi, curr);
            } else {
                arr[i] = maxi;
            }
        }
        arr[n-1] = -1;
        return arr;
    }
}