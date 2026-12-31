class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
        this.next = null;
    }
}

class MyCircularQueue {
    private int space;
    private ListNode head;
    private ListNode tail;

    public MyCircularQueue(int k) {
        this.space = k;
        this.head = new ListNode(0);
        this.tail = this.head;
    }
    
    public boolean enQueue(int value) {
        if(isFull()) return false;

        ListNode cur = new ListNode(value);
        if(isEmpty()){
            this.head.next = cur;
            this.tail = cur;
        }else{
            this.tail.next = cur;
            this.tail = cur;
        }
        this.space--;
        return true;
    }
    
    public boolean deQueue() {
        if(isEmpty()) return false;

        this.head.next = this.head.next.next;
        if(this.head.next == null){
            this.tail = this.head;
        }
        this.space++;
        return true;
    }
    
    public int Front() {
        return isEmpty()?-1:this.head.next.val;
    }
    
    public int Rear() {
        return isEmpty()? -1:this.tail.val;
    }
    
    public boolean isEmpty() {
        return this.head.next == null;
    }
    
    public boolean isFull() {
        return this.space==0;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */