package Array;

public class array {
    public static void main(String[] args){
        String cars[]={"Volvo","BMW","Ford","Kia"};
        for(int i=0;i<4;i++){
            System.out.println(cars[i]);
        }

        cars[2]="Rengrover";
        for(int i=0;i<4;i++){
            System.out.println(cars[i]);
        }

        int  [] num= {1,2,3,4,5,6,7,8,8,9,0};
        int sum=0;
        for (int j=0; j<11; j++){
            System.out.println(num[j]);
        }

        // array sum


        for(int j=0; j<11;j++ ){
            sum+=num[j];
        }
        System.out.println("Sum of array is :="+sum);

        String [] abc={"Tejas","Prathamesh","Umesh","Sudip"};
        for (String sd:abc){
            System.out.println(sd);
        }

    }
}
