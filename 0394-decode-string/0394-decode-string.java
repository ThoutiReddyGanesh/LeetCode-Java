class Solution {
    public String decodeString(String s) {
    Stack <Integer> st=new Stack<>();
    Stack <StringBuilder> sb=new Stack<>();
      int num=0;
      StringBuilder cur=new StringBuilder();
      for(char ch:s.toCharArray()){
        if(Character.isDigit(ch)){
            num=num*10+(ch-'0');
        }
        else if(ch=='['){
            st.push(num);
            sb.push(cur);
            num=0;
            cur=new StringBuilder();
        }
        else if(ch==']'){
            int n=st.pop();
            StringBuilder prev=sb.pop();
            for(int i=0;i<n;i++){
                prev.append(cur);
            }
            cur=prev;
        }
        else{
            cur.append(ch);
        }
      }
    return cur.toString();
    }
}
