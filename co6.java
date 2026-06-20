public class TravelKnapsack {

    public static void main(String[] args) {

        int value[] =
                {60,100,120};

        int cost[] =
                {10,20,30};

        int budget = 50;

        int n = value.length;

        int dp[][] =
                new int[n+1][budget+1];

        for(int i=0;i<=n;i++) {

            for(int w=0;w<=budget;w++) {

                if(i==0 || w==0)
                    dp[i][w]=0;

                else if(cost[i-1]<=w)

                    dp[i][w]=Math.max(
                            value[i-1]
                                    + dp[i-1][w-cost[i-1]],
                            dp[i-1][w]);

                else
                    dp[i][w]=dp[i-1][w];
            }
        }

        System.out.println(
                "Maximum Package Value = "
                        + dp[n][budget]);
    }
}