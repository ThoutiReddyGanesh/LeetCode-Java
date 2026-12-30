class Solution {
    public String kthDistinct(String[] arr, int k) {
        ArrayList<String> al=new ArrayList<>();
       LinkedHashMap<String,Integer> hm=new LinkedHashMap<>();
       for(String x:arr) hm.put(x,hm.getOrDefault(x,0)+1);
       for(String x:hm.keySet()){
        if(hm.get(x)==1) al.add(x); 
       }
       if(k>al.size()) return "";
    return al.get(k-1);
    }
}