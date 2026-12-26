class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer>  hm=new HashMap<>();
        ArrayList<Integer> al=new ArrayList<>();
        for(int x:bulbs) hm.put(x,hm.getOrDefault(x,0)+1);
        for(int x:hm.keySet()){
            if(hm.get(x)%2!=0) al.add(x);
        }
    Collections.sort(al);
    return al; 
    }
}