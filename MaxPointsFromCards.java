public class MaxPointsFromCards{
    
    public static int maxscore(int[] cardpoints, int k ){
        int n = cardpoints.length;


        if(k==n){
            int total = 0;
            for(int x:cardpoints){
                total+=x;
            }
            return total;
        }

        int windowsize =n-k;

        int totalsum =0;
        for(int x:cardpoints){
            totalsum+=x;
        }

        int windowsum =0;

        for(int i =0;i<windowsize;i++){
            windowsum+=cardpoints[i];
        }

        int minsum = windowsum;

        for(int i =windowsize;i<n;i++){ 
            windowsum+=cardpoints[i];
            windowsum-=cardpoints[i-windowsize];
            minsum = Math.min(minsum,windowsum);
        }

        return totalsum-minsum;
    }

    public static void main(String[] args) {
        int cardpoints[] = {1,2,3,4,5,6,1};
        int k = 3;
        int res = maxscore(cardpoints,k);
        System.out.println("Maximum score from cards: " + res);
    }
}