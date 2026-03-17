package ques1;

class Node{
    int val;
    Node next;
    //constructor:
    Node(){
        this.val = 0;
        next = null;
    }
    Node(int val){
        this.val = val;
        next = null;
    }
}


class QueueDemo implements QueueImpl{
int capacity = 10;
int currSize = 0;
private Node head = null;
private Node tail = null;

    public void enqueue(int val) throws OverFlowException{
        if(currSize==10) throw new OverFlowException("Queue Full!");
        Node newNode = new Node(val);
        if (head == null) {
            head = newNode;
        } else {
            tail.next = newNode;
        }
        tail = newNode;
        currSize++;
    }

    public int dequeue() throws UnderFlowException{
        if(head==null) throw new UnderFlowException("Delete from Empty queue not allowed");

        //now queue is not empty:
        int val = head.val;
        head = head.next;
        //if after dequeue queue becomes empty:
        if(head == null){
            tail = null;
        }
        currSize--;
        return val;
    }


    public void display(){
        System.out.print("Queue: ");
        Node curr = head;
        while(curr!=null){
            System.out.print(curr.val+" ");
            curr = curr.next;
        }
        System.out.println();
    }

}
