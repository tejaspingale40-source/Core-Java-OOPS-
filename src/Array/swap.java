package Array;

public class swap {
    public static void main(String[] args){

        //  with third variable

        int a=10;
        int b=5;
        System.out.println("a="+a);
        System.out.println("b="+b);

        int y=a;
        a=b;
        b=y;

        System.out.println("After Swapping");
        System.out.println("a="+a);
        System.out.println("b="+b);


        // without third value

        int p=12;
        int q=20;
        System.out.println("p="+p);
        System.out.println("q="+q);

         p=p+q;
        System.out.println("after Swapping");
         q=p-q;
        System.out.println("q="+q);
        p=p-q;
        System.out.println("p="+p);


    }
}
