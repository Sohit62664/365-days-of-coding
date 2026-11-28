/* Structure of linked list Node
class Node
{
    int data;
    Node next;
    Node(int key)
    {
        data = key;
        next = null;
    }
}*/

class Solution {
  public Node reverseKGroup(Node head, int k) {
    // code here

    Node pre = null;
    boolean flag = true;
    Node temp = head;
    while (temp != null) {
      Node prehead = temp;
      int size = 0;

      while (temp != null && size < k) {
        size++;
        temp = temp.next;
      }

      Node next = null;

      if (temp != null)
        next = temp.next;

      Node newNode = reverse(prehead, size);

      if (pre != null) {
        pre.next = newNode;
      }
        //new tail which is prehead 
      prehead.next = next;
      pre = prehead;

      if (flag) {
        head = newNode;
        flag = false;
      }
    }

    return head;
  }

  Node reverse(Node head, int size) {

    Node pre = null;
    Node temp = head;

    while (temp != null && size-- > 0) {
      Node front = temp.next;
      temp.next = pre;
      pre = temp;
      temp = front;
    }

    return pre;
  }
}
