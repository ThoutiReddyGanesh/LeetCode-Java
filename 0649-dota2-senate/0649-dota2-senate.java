class Solution {
    public String predictPartyVictory(String s) {
        Queue<Integer> r=new LinkedList<>();
        Queue<Integer> d=new LinkedList<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='R') r.add(i);
            else d.add(i);
        }
        while(!r.isEmpty()&&!d.isEmpty()){
            int x=r.poll();
            int y=d.poll();
            if(x<y) r.add(x+s.length());
            else d.add(y+s.length());
        }
        if(r.isEmpty()) return "Dire";
        else return "Radiant";
    }
}