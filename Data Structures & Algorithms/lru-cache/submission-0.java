
class LRUCache {
    HashMap<Integer, Node> map;
    Node head;
    Node tail;
    int cap;

    public LRUCache(int capacity) {
        cap = capacity;
        map = new HashMap<>();

        head = new Node(0, 0);
        tail = new Node(0, 0);

        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        if (!map.containsKey(key)) return -1;

        Node curr = map.get(key);

        remove(curr);
        add(curr);

        return curr.value;
    }

    public void remove(Node curr) {
        curr.prev.next = curr.next;
        curr.next.prev = curr.prev;
    }

    public void add(Node curr) {
        curr.prev = tail.prev;
        curr.next = tail;

        tail.prev.next = curr;
        tail.prev = curr;
    }

    public void put(int key, int value) {

        if (map.containsKey(key)) {
            Node curr = map.get(key);
            curr.value = value;

            remove(curr);
            add(curr);
            return;
        }

        if (map.size() >= cap) {
            Node lru = head.next;
            remove(lru);
            map.remove(lru.key);
        }

        Node curr = new Node(key, value);

        add(curr);
        map.put(key, curr);
    }
}

class Node {
    int key;
    int value;
    Node next;
    Node prev;

    Node(int key, int value) {
        this.key = key;
        this.value = value;
    }
}
