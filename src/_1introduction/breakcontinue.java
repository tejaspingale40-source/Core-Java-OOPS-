package _1introduction;

public class breakcontinue {
    public static void main(String[] args){

        // use break and continue keyword
        int i;

        int[] num={10,20,30,40,50,60,70,80,90,100};{

            System.out.println("All array element");

            //  break keyword stop the pgm execution after specific condition is true.

            for (i=0;i<num.length;i++) {
                if(num[i]==50){
                    break;}

                System.out.println(num[i]);}

            // continue key word skip the specific element when condition is true and execute again.


            {
                for (i=0;i<num.length;i++) {
                    if(num[i]==80){
                        continue;}

                    System.out.println(num[i]);}
            }

            }
        }

    }

