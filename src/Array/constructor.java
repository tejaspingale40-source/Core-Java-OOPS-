package Array;

public class constructor {
    constructor(){
        System.out.println("TEJAS NAGESH PINGALE");
    }

    constructor(String n,int a){
        String name=n;
          int age=a;
        System.out.println(n);
        System.out.println(a);




    }


    public static void main(String[] args){

        constructor c=new constructor();
        constructor c2=new constructor( "Tejas ",20);

    }
}
