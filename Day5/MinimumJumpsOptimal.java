
public class MinimumJumpsOptimal{
    public static void main(String[] args){
        int arr[]={2,3,1,1,4};

        int jumps=0;
        int end=0;
        int max=0;

        for(int i=0;i<arr.length-1;i++){
            if(i+arr[i]>max){
                max=i+arr[i];
            }

            if(i==end){
                jumps++;
                end=max;
            }
        }

        System.out.println(jumps);
    }
}
