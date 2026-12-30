class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> ans=new HashMap<>();

        for(int i=0;i<arr.length;i++){
            ans.put(arr[i],ans.getOrDefault(arr[i],0)+1);
        }
        for(int i=0;i<arr.length;i++){
            if(ans.get(arr[i])==1)
            k--;

            if(k==0){
                return arr[i];
            }
        }
        return "";
    }
}