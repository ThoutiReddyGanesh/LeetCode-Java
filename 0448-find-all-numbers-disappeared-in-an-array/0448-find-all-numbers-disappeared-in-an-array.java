class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        ArrayList<Integer> al=new ArrayList<>();
        HashSet<Integer> hs=new HashSet<>();
        for(int x:nums) hs.add(x);
        for(int i=1;i<nums.length+1;i++){
            if(!hs.contains(i)) al.add(i);
        }
    return al;
    }
}