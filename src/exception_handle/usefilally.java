package exception_handle;

public class usefilally {
    public static void main(String[] args) {

        int a=12;
        int b=0;

                try
                {
                    int c=a/b;
                    System.out.println("Addition of a & b"+c);
                }
                catch (ArithmeticException e)
                {
                    System.out.println("exception occurs");
                }
                finally {
                    System.out.println("exception handled");
                }
    }




}
