class Solution {
    public String kthDistinct(String[] arr, int k) {
        int l = arr.length;
        if(k>l) return "";
        HashMap<String,Integer> map = new HashMap<>();
        for(int i=0;i<l;i++) {
            if(map.containsKey(arr[i])) {
                map.put(arr[i],map.get(arr[i])+1);
            } else {
                map.put(arr[i],1);
            }
        }

        String result = "";
        int found = 0;
        for(int i = 0;i<l;i++) {
            if(map.get(arr[i])==1) {
                result = arr[i];
               found++;
            }
            if(found==k) {
                return result;
            }
        }
        return "";
    }
}