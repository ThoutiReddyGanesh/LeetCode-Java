class Solution{
    int expand(String s,int i,int j){
        while(i>=0 && j<s.length()){
            if(s.charAt(i)!=s.charAt(j)) break;
            i--;
            j++;
        }
        return j-i-1;
    }

    public String longestPalindrome(String str){
        int start=0;
        int max=0;
        for(int i=0;i<str.length();i++){
            int even=expand(str,i,i+1);
            int odd=expand(str,i,i);
            int cur_max=Math.max(even,odd);
            if(cur_max>max){
                max=cur_max;
                start=i-(cur_max-1)/2;
            }
        }
        return str.substring(start,start+max);
    }
}