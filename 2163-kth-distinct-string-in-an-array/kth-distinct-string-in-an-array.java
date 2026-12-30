class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        HashMap<String,Integer> map = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(!map.containsKey(arr[i])){
                map.put(arr[i],1);
            }
            else{
                map.put(arr[i],map.get(arr[i])+1);
            }
        }
        int cnt=k;
        for(String x:arr){
            if(map.get(x)==1){
                cnt--;
                if(cnt==0){
                    return x;
                }
            }
        }
        return "";
        
    }
}