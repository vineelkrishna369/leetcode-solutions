class Solution {
    public int minimumDifference(int[] nums, int k) {
        Arrays.sort(nums);
        int n = nums.length;
        int min1 = Integer.MAX_VALUE;
        int min =Integer.MAX_VALUE;
       
        for(int i=0;i+k-1<n;i++){
            min1 = nums[i+k-1]-nums[i];
            min = Math.min(min1,min);
        }
        
        return min;
        
    }
}