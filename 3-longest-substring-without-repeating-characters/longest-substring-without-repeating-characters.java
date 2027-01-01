class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = s.length();
//         int maxlen=0;
//         int left=0;

        HashSet<Character> set = new HashSet<>();
        // for(int right=0;right<l;right++){
        //     while(set.contains(s.charAt(right))){
        //         set.remove(s.charAt(left));
        //         left++;
        //     }
        //     set.add(s.charAt(right));
        //     maxlen = Math.max(maxlen,right-left+1);
        // }
        // return maxlen;
        int left =0;
        int max = 0;
        for(int r=0;r<l;r++){
            while(set.contains(s.charAt(r))){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(r));
            int cnt = r-left+1;
            max = Math.max(max,cnt);

        }
        return max;
        

    }
}