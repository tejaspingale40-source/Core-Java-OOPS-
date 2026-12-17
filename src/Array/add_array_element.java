package Array;

public class add_array_element {

    public static void main(String[] args) {
        add_array_element a = new add_array_element();
        a.add(10, 20, 30, 40, 50, 60, 70);
    }
// var arg method
    public void add(int... h) {
        int sum = 0;

        for (int x : h) {

            sum =sum+ x;


        }
        System.out.println(sum);
    }

}
