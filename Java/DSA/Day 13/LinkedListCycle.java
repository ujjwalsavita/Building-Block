// question Link :: https://leetcode.com/problems/linked-list-cycle/?envType=problem-list-v2&envId=linked-list


/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        // ListNode slow = head;
        // ListNode fast = head;


        // while(fast != null && fast.next != null){
        //     slow = slow.next;
        //     fast = fast.next.next;

        //     if(fast == slow) return true;
        // }

        // return false;

        Set<ListNode> st = new HashSet<>();

        ListNode temp = head;
        while(temp != null){
            if(st.contains(temp)) return true;

            st.add(temp);
            temp = temp.next;
        }

        return false;



    }
}