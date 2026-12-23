/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode partition(ListNode head, int x) {
        ArrayList<Integer> ans=new ArrayList<>();
        ListNode temp=head;
        while(temp!=null){
            ans.add(temp.val);
            temp=temp.next;
        }
        ArrayList<Integer> al=new ArrayList<>();
        for(int i=0;i<ans.size();i++){
            if(ans.get(i)<x) al.add(ans.get(i));
        }
        for(int i=0;i<ans.size();i++){
            if(ans.get(i)>=x) al.add(ans.get(i));
        }
        ListNode nhead=null;
        ListNode ntail=null;
        for(int y:al){
            ListNode newnode=new ListNode(y);
            if(nhead==null){
                nhead=newnode;
                ntail=newnode;
            }
            else{
                ntail.next=newnode;
                ntail=newnode;
            }

        }
    return nhead;  
    }
}