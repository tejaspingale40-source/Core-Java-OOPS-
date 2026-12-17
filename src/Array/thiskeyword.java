package Array;

public class thiskeyword {
    int y =100;
    String a="Tejas";

    void Show() {
        int y = 32;
        String a = "Prathamesh";
        System.out.println("My name is " + this.a);
        System.out.println("value of y :=" + this.y);

        System.out.println("My name is " + a);
        System.out.println("value of y :=" + y);
    }
        public static void main(String [] args){
        thiskeyword t=new thiskeyword();
        t.Show();
        }


}
