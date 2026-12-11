
public class NonAdjacentSum{
    public static void main(String[] args){
        int arr[]={3,2,7,10};

        int prev2=0;
        int prev1=0;

        for(int i=0;i<arr.length;i++){
            int take=prev2+arr[i];
            int notTake=prev1;

            int current=Math.max(take,notTake);

            prev2=prev1;
            prev1=current;
        }

        System.out.println(prev1);
    }
}
