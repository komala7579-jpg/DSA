public class Maxproductsub {
    public static void main(String[] args) {
        int n[]={5,-3,5};

        int maxcurrent=n[0];
        int mincurrent=n[0];
        int maxpro=n[0];

        for(int i=1;i<n.length;i++){
            int temp=maxcurrent;

            maxcurrent=Math.max(n[i],Math.max(maxcurrent*n[i],mincurrent*n[i]));
            mincurrent=Math.min(n[i],Math.min(temp*n[i],mincurrent*n[i]));

            maxpro=Math.max(maxpro,maxcurrent);
        }

        int prefix=1;
        int suffix=1;
        int circular=1;

        for(int i=0;i<n.length-1;i++){
            prefix=prefix*n[i];
            suffix=suffix*n[n.length-1-i];

            circular=Math.max(circular,Math.max(prefix,suffix));
        }

        System.out.println(Math.max(maxpro,circular*n[n.length-1]));
    }
}