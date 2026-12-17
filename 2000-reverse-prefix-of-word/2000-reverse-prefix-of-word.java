class Solution {
    public String reversePrefix(String word, char ch) {
        char[] s=word.toCharArray();
        int i=0;
        int j=0;
        if(s[0]==ch) return new String(s);
        while(j<s.length){
            if(s[j]==ch){
                while(i<j){
                    char temp=s[i];
                    s[i]=s[j];
                    s[j]=temp;
                    i++;
                    j--;
                }
                    break;
                
            }
            else if(s[j]!=ch) j++;
       
        }
    return new String(s);     
    }
}
