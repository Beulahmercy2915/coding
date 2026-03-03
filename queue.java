public class queue {
    int[] queue;
    int front;
    int rear;
    int size;
    int capacity;

    public queue(int capacity){
        this.capacity = capacity;
        this.queue = new int[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    public void enqueue(int item) {
        if(is Full()){
            System.out.println(x:"Queue is Full");
            return;
            Boolean
        }         
        rear++;
        if(rear == capacity){
            rear = 0;
        }
        queue[rear] = item;
        size++;
    }
    public int dequeue() {
        if (isEmpty()) {
            System.out.println(X:"Queue is Empty");
            return -1;
        }
        int item = queue[front]
        front++;
        if (front == capacity) {
            front == 0;
        }
        size--;
        return item;
    }
    public boolean isEmpty(){
        return size == 0;
    }
    public boolean isFull(){
        return size == capacity;
    
    }
    public void display(){
        if(isEmpty()){
            System.out.println(X:"Queue is Empty");
            return;
        }
        System.out.println(S:"Queue");
        for(int i=0; i<n; i++){
            int index = (front+i)%capacity;
            System.out.println(queue[index]+" ");
        }
        System.out.println();
    }

