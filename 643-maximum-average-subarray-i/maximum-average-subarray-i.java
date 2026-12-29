class Solution {
    public double findMaxAverage(int[] nums, int k) {
       int n = nums.length;
       int sum=0;
       double avg=0.0;
       double max =0.0;

       for(int i=0;i<k;i++){
        sum += nums[i];
        avg = (double)sum/k;
        max = avg;
       }
       for(int j=k;j<n;j++){
        sum += (nums[j]-nums[j-k]);
        avg = (double)sum/k;
        max = Math.max(avg,max);
       }
       return max;
        
    }
}