package Array;

import java.util.Scanner;

public class Uvaletochage {
    String name;
    int age;

    public void checkage(){
        Scanner s1= new Scanner(System.in);

        System.out.println("Enter the name:=");
        name=s1.nextLine();
        System.out.println("enter the age:=");
        age=s1.nextInt();

    }
    public void result(){
        if(age>=18){
            System.out.println(name+"  you can vote ");
        }
        else {
            System.out.println(name+"  you can not vote  ");
        }
    }



    public static void main(String[] args){
        Uvaletochage obj=new Uvaletochage();
        obj.checkage();
        obj.result();

    }
}
