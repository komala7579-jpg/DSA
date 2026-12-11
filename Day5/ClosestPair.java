
import java.util.*;

public class ClosestPair{
    public static void main(String[] args){
        int arr[]={10,22,28,29,30,40};
        int k=54;

        Arrays.sort(arr);

        int left=0;
        int right=arr.length-1;
        int min=Integer.MAX_VALUE;
        int a=0;
        int b=0;

        while(left<right){
            int sum=arr[left]+arr[right];
            int diff=sum-k;

            if(diff<0){
                diff=-diff;
            }

            if(diff<min){
                min=diff;
                a=arr[left];
                b=arr[right];
            }

            if(sum<k){
                left++;
            }
            else{
                right--;
            }
        }

        System.out.println(a+" + "+b+" = "+(a+b));
    }
}
