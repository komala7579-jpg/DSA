
public class DuplicateMissing{
    public static void main(String[] args){
        int arr[]={1,2,2,4,5};
        int n=arr.length;

        int count[]=new int[n+1];

        for(int i=0;i<n;i++){
            count[arr[i]]++;
        }

        int duplicate=0;
        int missing=0;

        for(int i=1;i<=n;i++){
            if(count[i]==2){
                duplicate=i;
            }

            if(count[i]==0){
                missing=i;
            }
        }

        System.out.println("Duplicate: "+duplicate);
        System.out.println("Missing: "+missing);
    }
}
