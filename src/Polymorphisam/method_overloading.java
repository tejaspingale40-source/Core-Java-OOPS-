package Polymorphisam;

public class method_overloading {
    String name , city;
    int age;
    long mobile;


    public void enter(String name){
        this.name=name;
        System.out.println("My name is "+name);

    }
    public void enter(String name, int age){
        this.name=name;
        this.age=age;
        System.out.println("My name is "+name +" & Age is  "+age);

    }
    public void enter(String name, int age ,String city){
        this.name=name;
        this.age=age;
        this.city=city;
        System.out.println("My name is "+name +" & Age is  "+age+" I live in "+city);
    }
    public void enter(String  name,int age,String city,long mobile){
        this.name=name;
        this.age=age;
        this.city=city;
        this.mobile=mobile;
        System.out.println("My name is "+name +" & Age is  "+age+" I live in "+city+" Mobile no is  "+mobile);
    }
}
