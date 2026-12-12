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
    public ListNode mergeKLists(ListNode[] lists) {
       List<Integer> al = new ArrayList<>();
       for(ListNode lst:lists)
       {
        while(lst!=null)
        {
            al.add(lst.val);
            lst=lst.next;
        }
       }
       Collections.sort(al);
       ListNode res = new ListNode(0);
       ListNode curr = res;
       for(int i:al)
       {
        curr.next=new ListNode(i);
        curr=curr.next;
       }

       return res.next;
    }
}
