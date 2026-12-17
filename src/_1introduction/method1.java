package _1introduction;
import java.util.Scanner;

public class method1 {

    static void verify(){
        Scanner ab=new Scanner(System.in);
        System.out.println("enter the age :"+ " ");

        int age= ab.nextInt();
        if (age>=18){
            System.out.println("you can vote");
        }
        else {
            System.out.println("you can not vot");
        }

    }

        static void square(){
    Scanner ab=new Scanner(System.in);
    System.out.println("enter the number to find squre");
    int a= ab.nextInt();
    System.out.println("square is : "+a*a);

    }

   public static void main(String[] args){
        method1 p=new method1();
        p.verify();

        p.square();
}
}