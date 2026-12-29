public class ClambingStars {


    public static int clambingStairs(int n){


        if(n<=1) return n;


        int[] dp=new int[n+1];


        dp[0]=0;
        dp[1]=1;

        for(int i=2;i<=n;i++){
            dp[i]=dp[i-1]+dp[i-2];
        }
        return dp[n];
    }


    public static void main(String[] args) {

        int[] testCases={2,3,4,5,6};
        for(int n : testCases){
            System.out.println("Number of ways to climb " + n + " stairs: " + clambingStairs(n));
        }
    }
}
