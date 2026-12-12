class Solution {
    public int largestRectangleArea(int[] heights) {
        int n=heights.length;
        int[] left=new int[n];
        int[] right=new int[n];
        Stack<Integer> s1=new Stack<>();
        Stack<Integer> s2=new Stack<>();
        for(int i=0;i<n;i++){
            while(!s1.isEmpty()&&heights[i]<=heights[s1.peek()])
                s1.pop();
            if(s1.isEmpty()) left[i]=-1;
            else left[i]=s1.peek();
            s1.push(i);
        }
        for(int i=n-1;i>=0;i--){
            while(!s2.isEmpty()&&heights[i]<=heights[s2.peek()])
                s2.pop();
            if(s2.isEmpty()) right[i]=n;
            else right[i]=s2.peek();
            s2.push(i);
        }
        int max=0;
        for(int i=0;i<n;i++){
            int width=right[i]-left[i]-1;
            int area=heights[i]*width;
            max=Math.max(max,area);
        }
    return max;
    }
}