package _1introduction;

public class javaarray {
    public static void main(String[] args){
        System.out.println("java Array");
        int i;

        int[] num={10,20,30,40,50,60,70,80,90,100};
        {
            System.out.println("Befor the change");
            //access arrayb element using index number
            System.out.println(num[5]);

            System.out.println("After the change");
            //change the array elment using index number.
            num[5] = 45;
            System.out.println(num[5]);

        }

        System.out.println("All array element");

        // when have to print all array element use length key word.

        for (i=0;i<num.length;i++)
            System.out.println(num[i]);

        {
            // the new keyword
            // we create fix size of empty array using new  key word  and fill the vale after.

            int[] num1 = new int[4];
            num1[0] = 9;
            num1[1] = 5;
            num1[2] = 8;
            num1[3] = 2;


            System.out.println(num1[3]);
            System.out.println("All array element of second array");
            for (i=0;i<num1.length;i++) {
                System.out.println(num1[i]);
            }
        }


    }
}
