class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> w) {
        if(!w.contains(endWord)) return 0;
        HashSet<String> wordList=new HashSet<>(w);
        int c=0;
        Queue<String> q=new LinkedList<>();
        q.add(beginWord);
        while(!q.isEmpty()){
            int n=q.size();
            for(int j=0;j<n;j++){
                String cur=q.poll();
                if(cur.equals(endWord)) return c+1;
                char s[]=cur.toCharArray();
                for(int i=0;i<s.length;i++){
                    char original=s[i];
                    for(char a='a';a<='z';a++){
                        s[i]=a;
                        String changed=new String(s);
                        if(wordList.contains(changed)){
                            q.add(changed);
                            wordList.remove(changed);
                        }
                    }

                    s[i]=original;
                }
            }
        c++;
        }
    return 0;
    }
}