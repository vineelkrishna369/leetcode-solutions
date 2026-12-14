class Solution {
    public int maxVowels(String s, int k) {
        int cnt=0;
        int max_cnt=0;
        int n = s.length();
        String A = "AEIOUaeiou";
        for(int i=0;i<k;i++){
            if(A.indexOf(s.charAt(i))!=-1){
                cnt++;
            }

            max_cnt = Math.max(cnt,max_cnt);

        }
        for(int i=k;i<n;i++){
            if(A.indexOf(s.charAt(i))!=-1){
                cnt++;
            }
            if(A.indexOf(s.charAt(i-k))!=-1){
                cnt--;
            }
            max_cnt = Math.max(max_cnt,cnt);
        }
        return max_cnt;
        
    }
}