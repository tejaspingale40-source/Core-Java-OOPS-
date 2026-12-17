package multi_threading;
// creating thread using implement runnable
class MyThread implements Runnable {
    public void run(){
        // task for thread

        for(int i=1;i<=10;i++){
            System.out.println("value of i is"+i);
           try{ Thread.sleep(1000);}
           catch (Exception e){

           }
        }
    }

    public static void main(String[] args) {

        // create object of MyThread

        MyThread t1=new MyThread();

        Thread thread=new Thread(t1);


        // object of MyAnotherThread
        MyAnotherThread t2=new MyAnotherThread();

        thread.start();
        t2.start();

    }
}
