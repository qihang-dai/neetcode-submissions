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
        Map<Node,Node> map = new HashMap<>();
        Node cur = head;
        while(cur != null){
            map.put(cur, new Node(cur.val));
            cur = cur.next;
        }

        for(Map.Entry<Node,Node> entry: map.entrySet()){
            Node key = entry.getKey();
            Node val = entry.getValue();
            val.next = map.get(key.next);
            val.random = map.get(key.random);
        }
        return map.get(head);
    }
}
