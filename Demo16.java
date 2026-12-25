public class Demo16 {
    public static void main(String[] args) {
        // Function in JAVA
        greet();
         //String name = "Mahi";
        // sayhy(name); // Argument
        sayhy("Mahi"); // Arguments
        getnum(); 
        System.out.println(getnum()); //10
        int i  = 5;
        int j = 5;
        //int r = multiply(i , j); //25
        //System.out.println(r);
        System.out.println(multiply(i , j));
        return; //optional
    }

    // NO I/P NO O/P
    static void greet() {
        System.out.println("Hello");
        return; // Optional
    } 

    // I/P NO O/P
    static void sayhy(String name) { // Number of parameter can be anything
        System.out.println("Hello " + name);
    }

    // NO I/P O/P
    static int getnum(){
        return 10;
    } 

    // I/P O/P
    static int multiply(int a, int b){
        // return (a * b);
        int result = a * b;
        return result;
    }
}
