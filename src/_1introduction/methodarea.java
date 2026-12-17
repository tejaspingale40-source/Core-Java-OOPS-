package _1introduction;

import java.util.Scanner;
public class methodarea {
    public static void area() {
        Scanner t=new Scanner(System.in);
        System.out.println("enter the side:=");
             int side= t.nextInt();


        int ar=side*side;
        System.out.println("area of square:=" + ar);


    }

    public static void add( int a,int b){
        int add1=a+b;
        System.out.println("addition of two no "+add1);

    }

    public static int sub(int x,int y){
        int sub1=x-y;
        return sub1;

    }

    public static void main(String[] args) {
        methodarea a1 = new methodarea();
        a1.area();

        a1.add(12,13);
        int w=a1.sub(646,75);
        System.out.println("sbstracion of x & y:="+w);

    }
}