package _1introduction;

public class IfElse {
    public static void main(String[] args) {

        // If

        if (20 > 18) {
            System.out.println("20 is gerter than 18");
        }


        // if else
        int a=10;
        int b=20;
        if(a>b)
        {
            System.out.println("A is greter than B");

        }
        else{
            System.out.println("B is greter than A");
        }


        // else if

       int  weather=2;  // 1= raining , 2=sunny , 3=cloudy

        if (weather==1){
            System.out.println("Bring an umbrella . ");

        }
        else if (weather==2){
            System.out.println("wear Sunglasses .");
        }

        else{

            System.out.println("Just go outside normally. ");
        }

    }
}