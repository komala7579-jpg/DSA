import java.util.Scanner;
public class Transpose{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int arr[][]=new int[2][2];
        int trans[][]=new int[2][2];

        System.out.println("Enter matrix");

        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                arr[i][j]=sc.nextInt();
            }
        }

        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                trans[i][j]=arr[j][i];
            }
        }

        System.out.println("Transpose:");

        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                System.out.print(trans[i][j]+" ");
            }
            System.out.println();
        }

        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                if(arr[i][j]!=trans[i][j]){
                    System.out.println("Not Symmetric Matrix");
                    return;
                }
            }
        }

        System.out.println("Symmetric Matrix");
    }
}