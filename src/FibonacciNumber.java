public class FibonacciNumber {


    public static int fib(int n){

        if(n<=1){
            return n;
        }

        int prev=0;
        int next=1;

        for(int i=2;i<n;i++){
            int sum=prev+next;
            prev=next;
            next=sum;
        }
        return prev+next;
    }

    public static void main(String[] args) {

        int n=5;
        int result=fib(n);
        System.out.println(result);
    }
}
