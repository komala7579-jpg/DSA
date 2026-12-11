public class DisjointArray{
    public static void main(String[] args){
        int a[]={1,3,5,7};
        int b[]={2,4,6,8};

        int found=0;

        for(int i=0;i<a.length;i++){
            for(int j=0;j<b.length;j++){
                if(a[i]==b[j]){
                    found=1;
                }
            }
        }

        if(found==0){
            System.out.println(true);
        }
        else{
            System.out.println(false);
        }
    }
}