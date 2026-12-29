// question Link :: https://leetcode.com/problems/remove-duplicates-from-sorted-list/?envType=problem-list-v2&envId=linked-list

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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode temp = head;
        while(temp != null && temp.next != null){
            if(temp.val == temp.next.val){
                temp.next = temp.next.next;
            }
            else{
                temp = temp.next;
            }
        }

        return head;


        // Set<Integer> st = new TreeSet<>();

        // ListNode temp = head;
        // while(temp != null){
        //     st.add(temp.val);
        //     temp = temp.next;
        // }

        // ListNode head2 = new ListNode(-1);
        // ListNode temp2 = head2;

        // for(int x : st){
        //     ListNode n = new ListNode(x);
        //     temp2.next = n;

        //     temp2 = temp2.next;
        // }

        // return head2.next;

    }
}