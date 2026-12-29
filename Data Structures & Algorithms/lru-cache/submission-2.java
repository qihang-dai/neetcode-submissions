class LRUCache {

    HashMap<Integer, Node> map;
    Node dummyHead;
    Node tail;
    int cap;
    public LRUCache(int capacity) {
        this.map = new HashMap<>();
        this.dummyHead = new Node();
        this.tail = new Node();
        dummyHead.next = tail;
        tail.prev = dummyHead;
        this.cap = capacity;
    }
    
    public int get(int key) {
        Node cur = map.get(key);

        if(cur == null) return -1;
        
        promote(cur);

        return cur.val;
    }
    
    public void put(int key, int value) {
        Node cur = map.get(key);
        if(cur == null){
            cur = new Node(key, value);
        }else{
            cur.val = value;
        }

        map.put(key, cur);

        promote(cur);

        if(map.size() > cap){
            removeTail();
        }
    }

    public void remove(Node cur){
        cur.prev.next = cur.next;
        cur.next.prev = cur.prev;
    }

    public void removeTail(){
        Node trueTail = tail.prev;
        remove(trueTail);
        map.remove(trueTail.key);

    }

    public void promote(Node cur){
        if(cur.prev!=null) remove(cur);

        Node oldHead = dummyHead.next;
        oldHead.prev = cur;
        cur.next = oldHead;
        dummyHead.next = cur;
        cur.prev = dummyHead;
    }
}

static class Node{

    Node prev;
    Node next;
    int key;
    int val;

    Node(){

    }
    Node(int key, int val){
        this.val = val;
        this.key = key;
        prev = null;
        next = null;
    }

}