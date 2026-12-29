// question Link :: https://leetcode.com/problems/reverse-linked-list/description/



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
    public ListNode reverseList(ListNode head) {
        ListNode past = null;
        ListNode present = head;
        ListNode future = null;


        while(present != null){
            future = present.next;
            present.next = past;

            past = present;
            present = future;
        }

        return past;


        // int len = 0;
        // ListNode temp = head;
        
        // while(temp != null){
        //     len++;
        //     temp = temp.next;
        // }

        // int []arr = new int[len];
        // temp = head;
        // int  i =0;

        // while(temp != null){
        //     arr[i] = temp.val;
        //     temp = temp.next;
        //     i++;
        // }

        // reverseArray(arr);

        // temp = head;
        // i= 0;
        // while(temp != null){
        //     temp.val = arr[i];
        //     temp = temp.next;
        //     i++;
        // }

        // return head;


    }
    public void reverseArray(int []arr){
        int st = 0;
        int end = arr.length-1;

        while(st <= end){
            int t = arr[st];
            arr[st] = arr[end];
            arr[end] = t;
            st++;
            end--;
        }
        return;
    }
}