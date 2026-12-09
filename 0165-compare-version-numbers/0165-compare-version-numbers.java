class Solution {
    public int compareVersion(String v1, String v2) {
        String ver1="";
        String ver2="";
        int i=0;
        int j=0;
        while(i<v1.length()){
            if(v1.charAt(i)!='.'){
                ver1+=v1.charAt(i);
            }
            else{
                ver1+=" ";
            }
            i++;
        }
        while(j<v2.length()){
            if(v2.charAt(j)!='.'){
                ver2+=v2.charAt(j);
            }
            else{
                ver2+=" ";
            }
            j++;
        }
        String a[]=ver1.split(" ");
        String b[]=ver2.split(" ");
        for(i=0,j=0;i<a.length||j<b.length;i++,j++){
            long x=0,y=0;
            if(i<a.length) x=Long.parseLong(a[i]);
            if(j<b.length) y=Long.parseLong(b[j]);

            if(x<y)return -1;
            if(x>y)return 1;
        }
        return 0;
    }
}