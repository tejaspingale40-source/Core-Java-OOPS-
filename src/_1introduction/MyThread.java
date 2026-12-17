
package _1introduction;

class MyThread implements Runnable {
    public void run(){
        // task for thread

        for(int i=1;i<=10;i++){
            System.out.println("value of i is"+i);
        }
    }

    public static void main(String[] args) {

        // create object of MyThread

        MyThread t1=new MyThread();

        Thread thread=new Thread(t1);
        thread.start();
    }
}
