/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Map<Node, Node> newMap = new HashMap<>();

        Node pointer = new Node(0);
        pointer.next = head;
        
        Node cur = head;
        while (cur != null) {
            Node newNode = newMap.computeIfAbsent(cur, k -> new Node(k.val));

            newNode.next = cur.next == null ? null :
                newMap.computeIfAbsent(cur.next, k -> new Node(k.val));

            newNode.random = cur.random == null ? null :
                newMap.computeIfAbsent(cur.random, k -> new Node(k.val));

            cur = cur.next;
        }


        return newMap.get(pointer.next);
    }
}
