class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        double max = Integer.MIN_VALUE;
        for(int i=0;i+k<=n;i++){
            int sum=0;

            for(int j=i;j<i+k;j++){
                sum += nums[j];
                


            }
            max = Math.max((double)sum/k,max);
        }
        return max;
        
    }
}