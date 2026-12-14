class Solution {
    public boolean backspaceCompare(String s,String t) {
        Stack<Character> st1=new Stack<>();
        Stack<Character> st2=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!='#') st1.push(s.charAt(i));
            else {
                if(!st1.isEmpty()) st1.pop();
        }
        }
        for(int i=0;i<t.length();i++){
            if(t.charAt(i)!='#') st2.push(t.charAt(i));
            else {
                  if(!st2.isEmpty()) st2.pop();
        }
        }
        String x="";
        String y="";
        while(!st1.isEmpty()){
            x+=st1.pop();
        }
         while(!st2.isEmpty()){
            y+=st2.pop();
        }
        if(x.equals(y)) return true;
    return false;
    }
}

