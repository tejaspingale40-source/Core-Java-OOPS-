package Array;

public class thisconstructor {

public thisconstructor(){
    this(2);
    System.out.println("Tejas");
}





public thisconstructor(int y){
    System.out.println(y*100);
}

//public thisconstructor(String x){
//    System.out.println(x);
//}

public static void main(String[] args){
    thisconstructor t=new thisconstructor();
}



}
