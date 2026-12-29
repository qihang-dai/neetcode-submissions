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
        
        promote(key);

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

        promote(key);

        if(map.size() > cap){
            removeTail();
        }
    }

    public void remove(int key){
        Node cur = map.get(key);
        cur.prev.next = cur.next;
        cur.next.prev = cur.prev;
    }

    public void removeTail(){
        int key = tail.prev.key;
        remove(key);
        map.remove(key);

    }

    public void promote(int key){
        Node cur = map.get(key);
        if(cur.prev!=null) remove(key);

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