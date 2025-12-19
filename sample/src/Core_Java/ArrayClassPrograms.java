package Core_Java;

import java.util.Scanner;

class Student {
    int id;
    String name;
    double mark [];
    Student(int id, String name, double mark[]) {
        this.id = id;
        this.name = name;
        this.mark = mark;
    }
    double total = 0.00;
    public double total () {

        for (double x: mark) {
            total = total+ x;
        }

        return total;
    }

    public double average () {
        return total/mark.length;
    }

    public String result () {
        String result = "pass";
        for (double x: mark) {
            if(x <= 35.0) {
                result = "fail";
                break;
            }
        }

        return result;
    }
}

public class ArrayClassPrograms {
    public static void main(String[] args) {
        Scanner sc1 = new Scanner(System.in);
        System.out.println("enter the size of the student");
        int size = sc1.nextInt();

        Student[] std = new Student[size];
        for (int i = 0; i<std.length; i++) {
            System.out.println("enter the student id ");
            int id = sc1.nextInt();
            System.out.println("enter the student name  ");
            String name = sc1.next();
         double mark [] = new double[5];
         for (int j = 0; j < mark.length; j++) {
             System.out.println("enter the mark = " + (j+1));
             mark[j] = sc1.nextInt();
         }
            std[i] =  new Student(id, name, mark);

        }
    }
}
