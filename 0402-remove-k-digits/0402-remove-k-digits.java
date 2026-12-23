class Solution{
    public String removeKdigits(String num,int k){
        Stack<Character> st=new Stack<>();
        for(char ch:num.toCharArray()){
            while(!st.isEmpty()&& k>0 && ch<st.peek()){
                st.pop();
                k--;
            }
            st.push(ch);
        }
        while(k>0){
            st.pop();
            k--;
        }
        String ans="";
        for(char ch:st)
            ans=ans+ch;
        int i=0;
        while(i<ans.length()&&ans.charAt(i)=='0')
            i++;
        ans=ans.substring(i);
        if(ans.length()==0) return "0";
    return ans;
    }
}