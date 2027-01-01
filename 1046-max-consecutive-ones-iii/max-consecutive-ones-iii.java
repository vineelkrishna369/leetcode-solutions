class Solution {
    
    //     public int longestOnes(int[] nums, int k) {
    // int n = nums.length;
    // int max = 0;

    // for (int i = 0; i < n; i++) {
    //     int cnt = 0;
    //     int a = k;

    //     for (int j = i; j < n; j++) {

    //         if (nums[j] == 1) {
    //             cnt++;
    //         } 
    //         else if (a > 0) {
    //             cnt++;
    //             a--;
    //         } 
    //         else {
    //             break;
    //         }

    //         max = Math.max(max, cnt);
    //     }
    // }

    // return max;
   public int longestOnes(int[] nums, int k) {

    // int left = 0;
    // int zeros = 0;
    // int max = 0;

    // for (int right = 0; right < nums.length; right++) {

    //     // Count zeros
    //     if (nums[right] == 0) {
    //         zeros++;
    //     }

    //     // Shrink window if zeros exceed k
    //     while (zeros > k) {

    //         if (nums[left] == 0) {
    //             zeros--;
    //         }

    //         left++;
    //     }

    //     // Calculate maximum window length
    //     max = Math.max(max, right - left + 1);
    // }

    // return max;
    int max = 0;
    int n = nums.length;
    int z = 0;
    int left = 0;
    for(int right=0;right<n;right++){
        if(nums[right]==0){
            z++;
        }
        while(z>k){
            if(nums[left]==0){
                z--;
            }
            left++;
        }
        
            max = Math.max(max,right-left+1);
        
    }
    return max;
}
}
    
       
                
                
