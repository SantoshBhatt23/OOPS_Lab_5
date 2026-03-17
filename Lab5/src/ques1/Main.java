package ques1;

public class Main {
    public static void main(String args[]) {
        QueueDemo qe = new QueueDemo();
        //queue:
        try {
            qe.dequeue(); // should throw underflow exception
        }catch(UnderFlowException ex){
            ex.printStackTrace();
        }
        for(int i = 0 ; i<10 ; i++){
            int newEntry = 5 * (i+1);
            try {
                qe.enqueue(newEntry);
            }catch(Exception e){
                e.printStackTrace();
            }
        }
        //queue: 5,10,15,20,25,30,35,40,45,50
        qe.display();
        try {
            qe.enqueue(55);//throws overflow exception
        }catch(OverFlowException e){
            e.printStackTrace();
        }
        //queue full!
        try {
            qe.dequeue();
            qe.dequeue();
            qe.display(); //15,20.....50
        } catch (UnderFlowException e) {
            e.printStackTrace();
        }
        try {
            qe.enqueue(200); //15,20...50,200
            qe.display();
        }catch(OverFlowException e){
            e.printStackTrace();
        }
    }
}
