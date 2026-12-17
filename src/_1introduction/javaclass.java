package _1introduction;

public class javaclass {
    int x=5;

    //class method

    static void mymethod(){
        System.out.println("My Name Tejas");
    }
    public static void main(String[] args){
        javaclass abc=new javaclass();
        System.out.println("the value of X :"+abc.x);
        mymethod();
    }
}
