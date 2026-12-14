class Solution {
    public String orderlyQueue(String s, int k) {
        if(k>1) {
            char arr[]=s.toCharArray();
            Arrays.sort(arr);
            return new String(arr);
        }
        String a=s+s;
        int i=1;
        String ans=s;
        while(i<s.length()) {
            String s2=a.substring(i,i+s.length());
            int c=ans.compareTo(s2);
            if(c>0) ans=s2;
            i++;
        }
         return ans;
    }
}