class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer> hm=new HashMap<>();
        int i=0;
        int j=0;
        int max=0;
        while(j<s.length()){
            if(!hm.containsKey(s.charAt(j))){
                hm.put(s.charAt(j),j);
                max=Math.max(max,j-i+1);
                j++;
            }
            else{
                hm.remove(s.charAt(i));
                i++;
            }
        }
        return max;
    }
}