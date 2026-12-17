public class fibonacci {
    public static void main(String[] args) {
        int n=10;
        int firstterm=0, seconsterm=1;

        for(int i=1;i<=n; i++){
            System.out.println(firstterm+" ,");

            int nextterm=firstterm+seconsterm;
            firstterm=seconsterm;
            seconsterm=nextterm;
        }
    }
}
