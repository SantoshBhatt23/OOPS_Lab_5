package ques3;
class Product{
    String productID;
    String Name;
    String CategoryID;
    float UnitPrice;
}

class ElectricalProduct extends Product{
    String VoltageRange;
    float Wattage;
    void setPrice(float price){
        UnitPrice = price;
    }
    void setWattage(float watt){
        Wattage = watt;
    }
}
public class main {
    public static void main(String[] args) {
        Product p1 = new Product();
        ElectricalProduct p2 = new ElectricalProduct();
        p2.CategoryID = "abc123";
        p2.Name = "Battery";
        p2.productID="XYZ232";
        p2.UnitPrice = 40.00f;
        p2.VoltageRange = "0-9V";
        p2.Wattage = 20.0f;

        //updating the price and wattage:
        p2.setPrice(100.0f);
        p2.setWattage(50.0f);
        System.out.println("Before updating: ");
        System.out.println("Product Name: "+p2.Name);
        System.out.println("Product ID: "+p2.productID);
        System.out.println("Category ID: "+p2.CategoryID);
        System.out.println("UnitPrice: "+p2.UnitPrice);
        System.out.println("Voltage range: "+p2.VoltageRange);
        System.out.println("Wattage: "+p2.Wattage);
        System.out.println("----------------------------------");
        System.out.println("after updating: ");
        System.out.println("Product Name: "+p2.Name);
        System.out.println("Product ID: "+p2.productID);
        System.out.println("Category ID: "+p2.CategoryID);
        System.out.println("UnitPrice: "+p2.UnitPrice);
        System.out.println("Voltage range: "+p2.VoltageRange);
        System.out.println("Wattage: "+p2.Wattage);
    }
}
