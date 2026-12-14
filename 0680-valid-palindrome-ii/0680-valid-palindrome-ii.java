class Solution{
    public boolean validPalindrome(String s){
        int i=0;
        int j=s.length()-1;
        int c=0;
        while(i<j){
            if(s.charAt(i)==s.charAt(j)){
                i++;
                j--;
            }
            else{
                if(c==1)return false;
                c++;
                int x=i+1;
                int y=j;
                while(x<y && s.charAt(x)==s.charAt(y)){
                    x++;
                    y--;
                }
                if(x>=y)return true;
                x=i;
                y=j-1;
                while(x<y && s.charAt(x)==s.charAt(y)){
                    x++;
                    y--;
                }
                if(x>=y)return true;
                return false;
            }
        }
        return true;
    }
}