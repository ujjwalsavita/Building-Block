// Question Link :: https://www.geeksforgeeks.org/problems/introduction-to-linked-list/1

/* Linked List Node Structure
class Node {
    int data;
    Node next;
    Node (int d) {
       data = d;
       next = null;
    }
};
*/
class Solution {
    public Node arrayToList(int arr[]) {
        Node head = new Node(-1);
        Node temp = head;
        
        for(int x : arr){
            Node n1 = new Node(x);
            temp.next = n1;
            temp = temp.next;
            
        }
        
        return head.next;
    }
}
