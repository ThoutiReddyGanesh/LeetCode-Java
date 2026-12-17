class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int x:nums) hm.put(x,hm.getOrDefault(x,0)+1);
        ArrayList<Integer> al=new ArrayList<>(hm.keySet());
        Collections.sort(al,(a,b)->Integer.compare(hm.get(b),hm.get(a)));
        int i=0;
        int arr[]=new int[k];
        for(int x:al){
            if(i==k)break;
            arr[i]=x;
            i++;
        }
    return arr;
    }
}