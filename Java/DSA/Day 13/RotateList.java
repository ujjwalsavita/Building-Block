// Question Link :: https://leetcode.com/problems/rotate-list/description/?envType=problem-list-v2&envId=linked-list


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
    public ListNode reverseList(ListNode head){
        ListNode prev = null;
        ListNode curr= head;
        ListNode currNext = null;
        while(curr != null){
            currNext = curr.next;
            curr.next = prev;

            prev = curr;
            curr = currNext;
        } 
        return prev;
    }
    public ListNode rotateRight(ListNode head, int k) {

        if(head == null || head.next == null) return head;
        ListNode temp = head;
        int len =0;
        while(temp != null){
            temp = temp.next;
            len++;
        }
        k = k % len;
        if(k == 0) return head;
        

        // step1 full revreses ho gayi hai
        head = reverseList(head);

        temp = head;
        for(int i = 1 ;i <= k - 1; i++){
            temp = temp.next;
        }
        
        ListNode x = temp.next; // k  to end
        temp.next = null; // head vali list me 0 to k-1
        ListNode l1 = reverseList(head); // 0 to k- 1
        ListNode l2 = reverseList(x); // k to end

        temp = l1;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = l2;

        return l1;

        

        // // TC :: O(N)
        // // SC :: O(N)
        // if(head == null || head.next == null) return head;
        // int len = 0;
        // ListNode  temp = head;
        // // step 1 :: length of linkedlist
        // while(temp != null){
        //     len++;
        //     temp = temp.next;
        // }
        // // step 2: put all values into array from linkedlist
        // int arr[] = new int[len];
        // temp =  head;
        // int i = 0;
        // while(temp != null){
        //     arr[i++] = temp.val;
        //     temp = temp.next;
        // }

        // // step 3: rotate full array
        // k = k % len;
        // int st= 0;
        // int end = len-1;

        // reverse(arr, st, end);
        // reverse(arr, st, k - 1);
        // reverse(arr, k, end);

        // // step 4:: now put values from array to linkedlist
        // temp =  head;
        // i = 0;
        // while(temp != null){
        //     temp.val = arr[i++];
        //     temp = temp.next;
        // }

        // return head;
    }

    public void reverse(int arr[], int st, int end){
        while(st < end){
            int t = arr[st];
            arr[st] = arr[end];
            arr[end] = t;
            st++;
            end--;
        }
    }
}
