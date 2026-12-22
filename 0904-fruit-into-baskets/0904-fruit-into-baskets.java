class Solution {
    public int totalFruit(int[] fruits) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        int max=0;
        int i=0;
        int j=0;
        while(j<fruits.length){
            hm.put(fruits[j],j);
            j++;
            if(hm.size()>2){
                int min=Collections.min(hm.values());
                hm.remove(fruits[min]);
                i=min+1;
            }
            max=Math.max(max,j-i);
        }
    return max;
    }
}