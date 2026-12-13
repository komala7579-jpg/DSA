import java.util.Scanner;
import java.util.Stack;
public class BalancedParentheses{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter string");
        String s=sc.nextLine();

        Stack<Character> stack=new Stack<>();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);

            if(ch=='(' || ch=='{' || ch=='['){
                stack.push(ch);
            }
            else{
                if(ch==')' || ch=='}' || ch==']'){
                    if(stack.isEmpty()){
                        System.out.println("Not Balanced");
                        return;
                    }

                    char top=stack.pop();

                    if(top=='(' && ch!=')' ||
                       top=='{' && ch!='}' ||
                       top=='[' && ch!=']'){
                        System.out.println("Not Balanced");
                        return;
                    }
                }
            }
        }

        if(stack.isEmpty()){
            System.out.println("Balanced");
        }
        else{
            System.out.println("Not Balanced");
        }
    }
}