package ques1;

interface QueueImpl{
    void enqueue(int val) throws OverFlowException; // public and abstract by default
    int dequeue() throws UnderFlowException ;
    public abstract void display();
    public static void test(){
        System.out.println("testing wheter we can have a predefined function in an interface");
    }
}
