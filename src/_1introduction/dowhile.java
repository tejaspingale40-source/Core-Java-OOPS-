package _1introduction;

public class dowhile {
    public static void main(String[] args){

        int i=0;
        do{
            System.out.println("number :-"+i);
            i++;
        }
        while(i<5);

        System.out.println("even number");
    int j=10;
    do{
        System.out.println(j);
        j++;


    }
    while (j<10);


    // Real life example
        // print yatzy if the dice number is 6


        int dice=1;

        while(dice<=6) {
            if (dice < 6) {
                System.out.println("no yatzy");
            } else {
                System.out.println("yatzy");
            }

            dice = dice + 1;
        }
    }

}
