class Solution {
    public boolean checkInclusion(String p, String s) {
        if(s.length()<p.length()) return false;
        int freq1[]=new int[26];
        int freq2[]=new int[26];

        for(int i=0;i<p.length();i++){
            int x=s.charAt(i)-'a';
            freq1[x]++;
            int y=p.charAt(i)-'a';
            freq2[y]++;
        }
        for(int i=0;i<s.length()-p.length();i++){
            if(Arrays.equals(freq1,freq2)) return true;;
            freq1[s.charAt(i+(p.length()))-'a']++;
            freq1[s.charAt(i)-'a']--;
        }
           if(Arrays.equals(freq1,freq2)) return true;
        return false;
    }
}
