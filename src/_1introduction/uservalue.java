package _1introduction;

import java.util.Scanner;

public class uservalue {
    public static void main(String[] args){

        Scanner teja=new Scanner(System.in);
        System.out.println("enter your your name and college name :");

        String name=teja.nextLine();
        String college=teja.nextLine();


        System.out.println("My name is "+name);
        System.out.println("I am studying in "+college);



        System.out.println("enter your age to verifying youcan vote or not:");
        int age= teja.nextInt();

        if(age>=18){
        System.out.println("you can vote");
        }
        else {
        System.out.println("you can not vote");}
    }
    }


