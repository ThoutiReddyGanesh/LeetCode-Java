class Solution {
    public String[] findWords(String[] words) {
        ArrayList<String> al=new ArrayList<>();
        String row1="qwertyuiop";
        String row2="asdfghjkl";
        String row3="zxcvbnm";
        for(int i=0;i<words.length;i++){
            String s=words[i].toLowerCase();
            int c1=0,c2=0,c3=0;
            for(int j=0;j<s.length();j++){
                if(row1.contains(""+s.charAt(j))) c1++;
                else if(row2.contains(""+s.charAt(j))) c2++;
                else if(row3.contains(""+s.charAt(j))) c3++;
            }
            if(c1==s.length()) al.add(words[i]);
            else if(c2==s.length()) al.add(words[i]);
            else if(c3==s.length()) al.add(words[i]);
        }
    return al.toArray(new String[0]);
    }
}