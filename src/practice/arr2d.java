package practice;

public class arr2d {
    public static void main(String[] args) {

        int mat[][]={{1,2,3},{4,5,6}};
        int sum=0;

                for (int i=0;i<4;i++){
                    for (int j=0;j<4;j++){

                        sum+=i;
                        sum+=j;
                    }
                    System.out.println("sum"+sum);
                }
    }
}
