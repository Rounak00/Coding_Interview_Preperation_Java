/*  
// Stack main function (LIFO)
* Push - insert from top
* Pop - remove from top
* Top/Peek - top element
* iosEmpty - return flag
* size -return size of stack
* Uderflow and Overflow  a error that need to handle 
*/


// Array based Stack

class MyStack {
    int arr[];
    int cap;
    int top;
    MyStack(int c){
        top=-1;
        cap=c;
        arr=new int[c];
    }

    void push(int ele){
        if(top == cap-1){
            System.out.println("This is a Overflow");
            return;
        }
        top++;
        arr[top]=ele;
    }
    boolean isEmpty(){
        return (top==-1);
    }
    int peek(){
        if(isEmpty()){
            System.out.println("Empty Array !!");
            return -1;
        }
      return arr[top];        
    }
    int pop(){
        if(isEmpty()){
            System.out.println("Empty Array !!");
            return -1;
        }
        int res=arr[top];
        top--;
        return res; 
    }
    int size (){
        return top+1;
    }
}


//Linked List based Stack
class Node{
    int data;
    Node next;
    Node (int d){
        data=d;
        next=null;
    }
}

class MyStack{
   Node head;
   int sz;//size
   
   MyStack(){
    head=null;
    sz=0;
   }

   int size(){ return sz; }

   boolean isEmpty(){ return head==null; }

   void push(int ele){
     Node temp=new Node(ele);
     temp.next=head;
     head=temp;
     sz++;
   }

   int peek(){
    if(head==null){ return Integer.MAX_VALUE;}
      return head.data;
   }

   int pop(){
    if(head==null){ return Integer.MAX_VALUE;}
    int res=head.data;
    head=head.next;
    sz--;
    return res;
   }
}

//-----------------------------------------------------------------
/*
* QUEUE [FIFO]
* enqueue - insert
* dequeue - delete
* getFront - get fornt element
* getRear - get rear element
* size - size of the queue
* isEmpty - empty or not bool value
*/


// Array based Queue
class MyQueue{
    int sz, cap;
    int []arr;
    MyQueue(int c){
        arr=new int[c];
        cap=c;
        sz=0;
    }


    void enqueue(int ele){
        if(isFull()){System.out.println("Queue is full"); return;}
        arr[sz]=ele;
        sz++;
    }
    void deque(){
        if( isEmpty() ) {{System.out.println("Queue is empty"); return; }}
        for(int i=0;i<sz-1;i++){
            arr[i]=arr[i+1];
        }
        sz--;
    }
    int getFront(){
        if(isEmpty()) return -1;
        return arr[0];
    }
    int getRear(){
        if(isEmpty()) return -1;
        return arr[sz-1];
    }
    boolean isFull(){ return sz==cap; }
    boolean isEmpty(){ return sz==0; }
    int size(){return sz; }
}


// id circular array for all operation O(1)

// Circular Array Based Queue

class MyQueue {
    int sz, cap;
    int[] arr;
    int front, rear;

    MyQueue(int c) {
        arr = new int[c];
        cap = c;
        sz = 0;
        front = 0;
        rear = -1;
    }

    void enqueue(int ele) {
        if (isFull()) {
            System.out.println("Queue is full");
            return;
        }

        rear = (rear + 1) % cap;
        arr[rear] = ele;
        sz++;
    }

    void deque() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        front = (front + 1) % cap;
        sz--;
    }

    int getFront() {
        if (isEmpty()) return -1;

        return arr[front];
    }

    int getRear() {
        if (isEmpty()) return -1;

        return arr[rear];
    }

    boolean isFull() {
        return sz == cap;
    }

    boolean isEmpty() {
        return sz == 0;
    }

    int size() {
        return sz;
    }
}


//Linked List based Queue
// front(head), rear(tail)
class Node{
    int data;
    Node next;

    Node(int ele){
        data=ele;
        next=null;
    }
}

class MyQueue{
    Node front,rear;

    MyQueue(){
        front=null;
        rear=null;
    }

    void enqueue(int ele){
        Node tmp=new Node(ele);
        if(front==null){
            front=rear=tmp;
            return;
        }
        rear.next=tmp;
        rear=tmp;
    }

    void dequeue(){
        if(front == null) return;
        front=front.next;
        if(front==null){rear=null};
    }
}



//Dequeue
/**
 * Insert and Delete form both Frotn and Rear
 * we mostly use array only for basic DSA
 * insertFront
 * insertRear
 * deleteFront
 * deleteRear
 * getFront
 * getRear
 * isEmpty()
 * isFull()
 * size()
 */

//Simple implimentation front = 0 and rear = size-1

class MyDeque {
    int[] arr;
    int front, rear, size, capacity;

    MyDeque(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    // Insert at front
    void insertFront(int ele) {
        if (size == capacity) {
            System.out.println("Deque is Full");
            return;
        }

        if (size == 0) {
            front = rear = 0;
        } else {
            front = (front - 1 + capacity) % capacity;
        }

        arr[front] = ele;
        size++;
    }

    // Insert at rear
    void insertRear(int ele) {
        if (size == capacity) {
            System.out.println("Deque is Full");
            return;
        }

        if (size == 0) {
            front = rear = 0;
        } else {
            rear = (rear + 1) % capacity;
        }

        arr[rear] = ele;
        size++;
    }

    // Delete from front
    int deleteFront() {
        if (size == 0) {
            System.out.println("Deque is Empty");
            return -1;
        }

        int ele = arr[front];

        if (size == 1) {
            front = 0;
            rear = -1;
        } else {
            front = (front + 1) % capacity;
        }

        size--;
        return ele;
    }

    // Delete from rear
    int deleteRear() {
        if (size == 0) {
            System.out.println("Deque is Empty");
            return -1;
        }

        int ele = arr[rear];

        if (size == 1) {
            front = 0;
            rear = -1;
        } else {
            rear = (rear - 1 + capacity) % capacity;
        }

        size--;
        return ele;
    }

    // Get front
    int getFront() {
        if (size == 0) return -1;
        return arr[front];
    }

    // Get rear
    int getRear() {
        if (size == 0) return -1;
        return arr[rear];
    }

    boolean isEmpty() {
        return size == 0;
    }

    boolean isFull() {
        return size == capacity;
    }

    void display() {
        if (size == 0) {
            System.out.println("Deque is Empty");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.print(arr[(front + i) % capacity] + " ");
        }
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {

        MyDeque dq = new MyDeque(5);

        dq.insertRear(10);
        dq.insertRear(20);
        dq.insertRear(30);

        dq.insertFront(5);
        dq.insertFront(1);

        dq.display(); // 1 5 10 20 30

        System.out.println(dq.deleteFront()); // 1
        System.out.println(dq.deleteRear());  // 30

        dq.display(); // 5 10 20

        System.out.println(dq.getFront()); // 5
        System.out.println(dq.getRear());  // 20
    }
}


