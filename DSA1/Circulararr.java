public class Circulararr {
    public static void main(String[] args) {
        int n[]={5,-3,5};

        int totalsum=0;
        int maxcurrent=n[0];
        int minsum=n[0];
        int maxSum=n[0];
        int mincurrent=n[0];

        totalsum=n[0];

        for(int i=1;i<n.length;i++){
            totalsum=totalsum+n[i];

            maxcurrent=Math.max(n[i],maxcurrent+n[i]);
            maxSum=Math.max(maxSum,maxcurrent);

            mincurrent=Math.min(n[i],mincurrent+n[i]);
            minsum=Math.min(minsum,mincurrent);
        }

        if(maxSum<0){
            System.out.println(maxSum);
        }
        else{
            System.out.println(Math.max(maxSum,totalsum-minsum));
        }
    }
}