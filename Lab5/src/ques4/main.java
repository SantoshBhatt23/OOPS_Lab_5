package ques4;

class Fruit{
    String name;
    String type;
    float price;

    Fruit(String name, String type, float price){
        this.name = name;
        this.type = type;
        this.price = price;
    }

    void displayFruit(){
        System.out.println("Fruit name: "+name);
        System.out.println("Fruit Type: "+type);
        System.out.println("Price : "+price);
    }
}
public class main {
    public static void main(String []args){
        Fruit Mango = new Fruit("Mango","single",50.0f);
        Fruit Grapes = new Fruit("Grapes","Bunch",100.0f);
        Mango.displayFruit();
        Grapes.displayFruit();
    }

}
