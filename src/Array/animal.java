package Array;

public  class animal {
    animal(){
        System.out.println("Animal is eating");
    }

    static class  Dog extends animal{
        Dog(){
            System.out.println("Dog is barking");
        }
    }
    public  class man {
        public static void main(String[] args) {
            Dog d = new Dog();
        }

    }
}
