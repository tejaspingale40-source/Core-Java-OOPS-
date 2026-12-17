package reallifeexample;

public class Even_Odd_number {
    public static void main(String[] args)
    {
     int i=0;
     System.out.println("even Number");
     for (i=0;i<50;i++) {
         if (i % 2 == 0) {
             System.out.println(i);
         }
     }


     // Odd number

        int j=0;
     System.out.println("Odd number");
     for(j=0;j<50;j++){
         if(j%2!=0){
             System.out.println(j);
         }
     }




    }
}