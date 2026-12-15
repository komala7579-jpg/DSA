public class Subarray {
    public static void main(String[] args) {
        int arr[]={-2,1,-3,4,-1,2,1,-5,4};
        int subarr[]={4,-1,2,1};
        int sum=0;
     for(int i=0;i<subarr.length;i++){
        sum=sum+subarr[i];
     }
     System.out.println(sum);
}
}