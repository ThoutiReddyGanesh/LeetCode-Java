class Solution {
    public String reverseWords(String s) {
        StringBuilder sb=new StringBuilder();
        String arr[]=s.trim().split(" +");
        for(int i=arr.length-1;i>=0;i--){
            sb.append(arr[i]+" ");
        }
        sb.delete(sb.length()-1,sb.length());

        return sb.toString();    
        
    }
}