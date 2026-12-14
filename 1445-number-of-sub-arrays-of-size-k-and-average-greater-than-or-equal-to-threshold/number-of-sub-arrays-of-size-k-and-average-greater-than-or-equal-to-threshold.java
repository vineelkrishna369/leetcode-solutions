class Solution {
    public int numOfSubarrays(int[] arr, int k, int t) {
        int cnt=0;
        int sum=0;
        int n = arr.length;
        for(int i=0;i<k;i++){
            sum += arr[i];
            
        }
        if((sum/k)>=t){
            cnt++;
        }
        for(int i=k;i<n;i++){
            sum += (arr[i]-arr[i-k]);
            if(sum/k>=t){
                cnt++;
            }
        }
        return cnt;
        
    }
}