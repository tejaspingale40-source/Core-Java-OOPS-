package multi_threading;

 class teja extends Thread{


     public void run() {
         System.out.println("This is the main method");
     }
 }

public class myclass {
    public static void main(String[] args) {

        System.out.println("Program started");

        for (int i=1;i<=5;i++)
        {
            System.out.println(i);

        }
        // Thread...
        // Object of current Thread
        Thread t=Thread.currentThread();
        // getName()
        String t2=t.getName();
        System.out.println("The name of current thread is  "+t2);

        //setName()

        t.setName("soni");
        System.out.println("New name of thread   "+t.getName());

        try {
            Thread.sleep(2000);
        }
        catch (Exception e){

        }

        System.out.println("ID of thread: "+t.getId());

        System.out.println("Priority  of thread: "+t.getPriority());

        teja t3=new teja();
        t3.start();

        System.out.println("Program ended");
    }
}
