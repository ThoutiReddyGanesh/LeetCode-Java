class Solution {
    public int countStudents(int[] stu, int[] sad) {
        Queue<Integer> q=new LinkedList<>();
        Stack<Integer> st=new Stack<>();
        for(int x:stu) q.add(x);
        for(int i=sad.length-1;i>=0;i--) st.push(sad[i]);
        int c=0;
        while(!q.isEmpty()){
            int a=q.poll();
            if(a==st.peek()){
                st.pop();
                c=0;
            }
            else{
                q.add(a);
                c++;
            }
            if(c==q.size())break;
        }
    return q.size();
    }
}