package exception_handle;

public class try_catch {
    public static void main(String[] args){
        System.out.println("Start");

        int a=60 ,b=0;



        try {
            int c;
            System.out.println( c=a/b);

        }
        catch (ArithmeticException e){
            System.out.println(e);
        }
        System.out.println("Stop");

    }
}
