public class Demo19 {
       static String name = "Mahi"; // global scope
        public static void main(String[] args) {
        // Scope of a variable
        int x = 4; // local scope
        int y = 5;
        System.out.println(x + "," + y);
        System.out.println(name);
        fun();
    }
    static void fun(){
        int x = 3; // local scope
        int y = 8;
        System.out.println(x + "," + y);
        System.out.println(name);
    }
}
