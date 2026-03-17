package ques6;

import java.util.Scanner;

class Student{
    String average(int m1,int m2, int m3){
        float avg = (m1+m2+m3)/3.0f;
        if(avg>50){
            System.out.println("Passed with average: "+ avg);
            return "Passed";
        }
        else{
            System.out.println("Failed with avg = "+avg+" (<50)");
            return "Failed";
        }
    }
    String name(String name){
        return name;
    }
}
public class Main {
    public static void main(String[]args){
        Student s1 = new Student();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name of student: ");
        String name = sc.nextLine();
        System.out.println("Enter the marks obatined in three exams: ");
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();
        s1.name(name);
        System.out.println("Name of student : "+ name);
        String result = s1.average(m1,m2,m3);
    }
}
