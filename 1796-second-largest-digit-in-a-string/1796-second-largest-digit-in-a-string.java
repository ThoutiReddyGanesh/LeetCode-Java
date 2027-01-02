class Solution {
    public int secondHighest(String s) {
        s=s.replaceAll("[a-zA-Z]","");
        char arr[]=s.toCharArray();
        Arrays.sort(arr);
        TreeSet<Character> ts=new TreeSet<>();
        for(char x:arr) ts.add(x);
        if(ts.size()<2) return -1;
    return ts.lower(ts.last())-'0';
    }
}