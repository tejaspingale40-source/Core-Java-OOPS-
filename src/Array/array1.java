package Array;

public class array1 {

    public static void main(String[] args){

        int num[]= {12,13,14,15,16,17,18,19,10,9};
        int sum=0;
        //double averagr=0;
        System.out.println("Elements of array");

        for(int a:num){

            System.out.println(a);

        }

        for (int i=0;i<10;i++){
            sum+=num[i];
        }
         Double avg=((double)sum/ (int)num.length);

        System.out.println("Sum of array: "+sum);
        System.out.println("Average of array :"+avg);
    }
}
