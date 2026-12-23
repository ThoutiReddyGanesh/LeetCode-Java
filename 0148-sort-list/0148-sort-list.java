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
    public ListNode sortList(ListNode head) {
        ArrayList<Integer> al=new ArrayList<>();
        ListNode temp=head;
        while(temp!=null){
            al.add(temp.val);
            temp=temp.next;
        }
        Collections.sort(al);
        ListNode nhead=null;
        ListNode ntail=null;
        for(int x:al){
            ListNode newnode=new ListNode(x);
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