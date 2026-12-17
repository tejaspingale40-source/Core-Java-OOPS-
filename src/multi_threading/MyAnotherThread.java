package multi_threading;

// creating thread using thread class
public class MyAnotherThread extends Thread {

    public void run(){
        // task for thread
        for(int i=10; i>=1; i--){
            System.out.println("Another thtead"+i);
            try{Thread.sleep(1000);}
            catch (Exception e){}
        }
    }


}
