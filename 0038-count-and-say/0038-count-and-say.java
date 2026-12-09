class Solution {
    public String countAndSay(int n) {
        String s="1";
        for(int k=2;k<=n;k++){
            int i=0;
            int j=1;
            int c=1;
            String ans="";
            while(j<=s.length()){
                if(j<s.length() && s.charAt(i)==s.charAt(j)){
                    c++;
                    j++;
                }
                else{
                    ans+=c;
                    ans+=s.charAt(i);
                    i=j;
                    j=i+1;
                    c=1;
                }
            }
            s=ans;
        }
    return s;
    }
}