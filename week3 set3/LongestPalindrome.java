import java.util.Scanner;

public class LongestPalindrome{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();

        String ans=""; // Longest palindrome store చేస్తుంది

        for(int i=0;i<s.length();i++){ // Starting index
            for(int j=i;j<s.length();j++){ // Ending index

                String temp=s.substring(i,j+1); // Substring తీసుకుంటుంది

                String rev=""; // Reverse store చేస్తుంది

                for(int k=temp.length()-1;k>=0;k--){
                    rev=rev+temp.charAt(k); // Reverse చేస్తుంది
                }

                if(temp.equals(rev) && temp.length()>ans.length()){
                    ans=temp; // Longest palindrome update
                }
            }
        }

        System.out.println(ans); // Final answer
    }
}