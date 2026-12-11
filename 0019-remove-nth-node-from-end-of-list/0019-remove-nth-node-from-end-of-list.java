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
    public ListNode removeNthFromEnd(ListNode head, int n) {
       ArrayList<Integer> al=new ArrayList<>();
       ListNode temp=head;
       while(temp!=null){
            al.add(temp.val);
            temp=temp.next;
       }
       al.remove(al.size()-n);
       ListNode newhead=null;
       ListNode tail=null;
       for(int x:al){
        ListNode newNode=new ListNode(x);
            if(newhead==null){
                newhead=newNode;
                tail=newNode;
            }
            else{
                tail.next=newNode;
                tail=newNode;
            }
       }
       return newhead;
    }
}