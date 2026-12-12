class Node{
    int key;
    int val;
    Node next;
    Node prev;

    public Node(int key,int val){
        this.key = key;
        this.val = val;
        this.next = null;
        this.prev = null;
    }
}



class LRUCache {

    int limit;
    HashMap<Integer,Node> map = new HashMap<>();
    Node head = new Node(-1,-1);
    Node tail = new Node(-1,-1);

    public LRUCache(int capacity) {
        head.next = tail;
        tail.prev = head;
        this.limit = capacity;
    }
    
    public int get(int key) {
        if(map.containsKey(key)){
            Node temp = map.get(key);
            int value = temp.val;
            delNode(temp);
            headAfterInsert(temp);
            return value;
        }else{
            return -1;
        }
    }

    public void headAfterInsert(Node temp){
        Node right = head.next;
        head.next = temp;
        temp.prev = head;
        temp.next = right;
        right.prev = temp;
    }

    public void delNode(Node temp2){
        Node left = temp2.prev;
        Node right = temp2.next;
        left.next = right;
        right.prev = left;
    }
    
    public void put(int key, int value) {
        if(!map.containsKey(key)){
            if(map.size()<limit){
                Node temp = new Node(key,value);
                headAfterInsert(temp);
                map.put(key,temp);
            }else{
                Node temp = tail.prev;
                int key2 = temp.key;
                map.remove(key2);
                delNode(temp);
                Node newNode = new Node(key,value);
                headAfterInsert(newNode);
                map.put(key,newNode);
            }
        }else{
            Node temp2 = map.get(key);
            delNode(temp2);
            temp2.val = value;
            headAfterInsert(temp2);
        }
    }
}
