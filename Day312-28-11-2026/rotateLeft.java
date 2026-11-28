/* Linked List Node Structure
class Node {
    int data;
    Node next;
    Node(int d){
        data=d;
        next=null;
   }
} */

class Solution {
    public Node rotate(Node head, int k) {
        // code here
        int n = 1 ;
        Node tail = head;
        
        while(tail.next!= null){
            tail = tail.next;
            n++;
        }
        
        k = k% n ;
        if(k== 0) return head;

        Node fast = head ;
        
        for(int i = 0 ; i< k-1 ; i++ ){
            fast = fast.next;
        }
        
        Node newHead = fast.next;
        fast.next = null;
        
        tail.next = head ;
        
        return newHead ; 
    }
}
