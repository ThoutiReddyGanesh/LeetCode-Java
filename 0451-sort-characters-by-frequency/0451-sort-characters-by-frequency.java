class Solution {
    public String frequencySort(String s) {
        HashMap<Character,Integer> hm=new HashMap<>();
        for(char x:s.toCharArray())
            hm.put(x,hm.getOrDefault(x,0)+1);
        int arr[][]=new int[hm.size()][2];
        int i=0;
        for(char x:hm.keySet()) {
            arr[i][0]=x;
            arr[i][1]=hm.get(x);
            i++;
        }
        Arrays.sort(arr,(a,b)->b[1]-a[1]);
        String ans="";
        for(int k=0;k<arr.length;k++) {
            for(int j=0;j<arr[k][1];j++){
                ans+=(char)arr[k][0];
            }
        }
    return ans;
    }
}