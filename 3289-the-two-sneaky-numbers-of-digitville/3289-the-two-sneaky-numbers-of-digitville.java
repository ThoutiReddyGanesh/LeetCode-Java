class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        ArrayList<Integer> al=new ArrayList<>();
        int freq[]=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            freq[nums[i]]++;
            if(freq[nums[i]]==2) al.add(nums[i]);
        }
        int i=0;
        int arr[]=new int[al.size()];
        for(int x:al) arr[i++]=x;
    return arr;
    }
}