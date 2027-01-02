class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<s.length();i++){
            int ch = s.charAt(i);
            if(ch >= 48 && ch<= 57){
                int x = ch-'0';
                list.add(x);
            }
        }
        int max = Integer.MIN_VALUE;
        for(int i=0;i<list.size();i++){
            max = Math.max(list.get(i),max);
        }
        // if(list.size()<=1){
        //     return -1;
        // }
        int c = -1;
        for(int i=0;i<list.size();i++){
             
            if(list.get(i)<max && list.get(i)>c){
                c  = list.get(i);

            }
            

        }
        // if(c==max){
        //     return -1;
        // }
        return c;
    }
}