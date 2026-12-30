class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map< String, Integer> map = new LinkedHashMap<>();
        for(String g:arr) {
            map.merge(g, 1, Integer::sum);
        }
        if(map.size()<k) return"";
        int c=0;
        String res="";
        for(String h:arr) {
            if(map.get(h) == 1) c++;
            if(c==k) return h;
        }
        return"";
    }
}