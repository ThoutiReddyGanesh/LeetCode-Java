class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
       ArrayList<Integer> al=new ArrayList<>();
       Stack<Integer> st=new Stack<>();
       HashMap<Integer,Integer> hm=new HashMap<>();
       for(int i=nums2.length-1;i>=0;i--){
        while(!st.isEmpty() && nums2[i]>=st.peek()) st.pop();
            if(st.isEmpty()) al.add(0,-1);
            else al.add(0,st.peek());
        st.push(nums2[i]);
        }
        for(int i=0;i<nums2.length;i++) 
            hm.put(nums2[i],al.get(i));
        int arr[]=new int[nums1.length];
        for(int i=0;i<nums1.length;i++){
            arr[i]=hm.get(nums1[i]);
        }
    return arr;
    }
        }
    