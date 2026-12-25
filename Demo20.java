public class Demo20 {
    public static void main(String[] args) {
    int z = fib(5);
    System.out.println(z);
    }
    static int fib(int n){
        if(n==0 || n==1){
            return 1;
        }
        int x = fib(n-1);
        int y = fib(n-2);
        return x + y;
    }
}
