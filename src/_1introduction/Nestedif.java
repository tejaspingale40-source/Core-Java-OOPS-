package _1introduction;

public class         Nestedif {
    public static void main(String[] args){

        int age=20;
        boolean isCitizen=true;
        if (age>=18){
            System.out.println("old enough to vote");

              if(isCitizen){
                  System.out.println("And you are Citizen , So can vote");
              }
              else{
                  System.out.println("But you must be citizen to vote");

              }
        }
        else {
            System.out.println("Not Old enough to vote");
        }
    }
}

