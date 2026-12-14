class Solution {
    public String customSortString(String order, String s) {
        int freq[]=new int[26];
        for(int i=0;i<s.length();i++){
            int x=s.charAt(i)-'a';
            freq[x]++;
        }
        String ans="";
        for(int i=0;i<order.length();i++){
            int x=order.charAt(i)-'a';
            for(int k=0;k<freq[x];k++){
                ans+=order.charAt(i);
            }
            freq[x]=0;
        }
        for(int i=0;i<26;i++){
            for(int k=0;k<freq[i];k++){
                ans+=(char)(i+'a');
            }
        }
    return ans;
    }
}