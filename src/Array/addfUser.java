package Array;

import java.util.Scanner;

public class addfUser {


    int x;
    int y;


    public void add(){
        Scanner s1= new Scanner(System.in);
        System.out.println("enter the value of x:=");
        x=s1.nextInt();
        System.out.println("enter the value of y:=");
        y=s1.nextInt();
        int v=x+y;
        System.out.println("the addition of x & y is := " + v);

    }
    public static void main(String[] args){
        addfUser as=new addfUser();
        as.add();
    }
}
