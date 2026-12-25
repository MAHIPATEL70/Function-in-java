public class Demo17 {
    public static void main(String[] args) {
    // Function Overloading
         int x = sum(3,5);
         System.out.println(x);

         int y = sum(4,6);
         System.out.println(y);

         int z = sum(7,8,7);
         System.out.println(z);

         int m = sum(1.1, 2.3);
         System.out.println(m);

         greet("mahi",20);

         greet(20,"Mahi");
         System.out.println(fun());
    }
   static int sum(int a, int b){
    return(a + b);
   }
   static int sum(int a, int b, int c){ // different no. of parameters
    return(a + b + c); 
   }
   static int sum(double a, double b){ // different types of parameters
    return (int)(a + b);
   }
   static void greet(String name, int age){
    System.out.println("Hi " + name + "Your age is " + age);
   }
   static void greet(int age, String name){ //  ordering of parameters
    System.out.println("Hi " + name + "Your age is " + age);
  }
  static int fun() {
    System.out.println("Hello");
    return 5;
  }
  static void fun2() {
    System.out.println("Hello");
    return;
  }
}
