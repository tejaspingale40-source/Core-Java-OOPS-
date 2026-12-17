package Array;

import java.util.Scanner;

public class Animalconstructor {

    private String name;
   private Double weight;
    private Boolean isDomestic;
//both are valid ;
    // String name;
    // Double weight;
    // Boolean isDomestic;


   Animalconstructor(){
       Scanner s1=new Scanner(System.in);
       System.out.println("enter the animal name:=");


        name=s1.nextLine();
        System.out.println("enter animal ewight:=");
        weight=s1.nextDouble();
        System.out.println("is animal domestic ");
        isDomestic=s1.hasNext();



   }
   void display(){
       System.out.println("Animal name is  "+name+" and his weight is "+weight +" & this is domestic "+isDomestic);
   }
public static void main(String[] args){

       Animalconstructor A=new Animalconstructor();
       A.display();
}

}
