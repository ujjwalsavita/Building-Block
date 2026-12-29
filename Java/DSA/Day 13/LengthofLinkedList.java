// Question Link :: https://www.geeksforgeeks.org/problems/count-nodes-of-linked-list/1


/* Structure of linked list Node
class Node{
    int data;
    Node next;

    Node(int a){
        data = a;
        next = null;
    }
}
*/
class Solution {
    public int getCount(Node head) {
        int len = 0;
        Node temp = head;
        
        while(temp != null){
            len++;
            temp = temp.next;
        }
        
        return len;
        
        
    }
}