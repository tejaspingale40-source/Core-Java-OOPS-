package _1introduction;
//Example if user enter correct code "Open the door"

public class Ifelsexample {

    public static void main(String[] args)
    {
      int Code =1210;

      if(Code==1210){
          System.out.println("You are enter correct code , so Open he Door");
      }
      else{

          System.out.println("invalid code");
      }



      // Ex> find out positive numbers and negative number

        int num =30;

      if (num>0){

          System.out.println("Positive Number");
      }
      else if(num<0){

          System.out.println("Number is negative");

      }
      else{
          System.out.println("the value is zero");
      }

     // Ex> find number is Even or Odd

     int num1= 53;

      if(num1%2==0){
          System.out.println("Nunber is Even");
      }

      else{
          System.out.println("Number is Odd");
      }

    }
}
