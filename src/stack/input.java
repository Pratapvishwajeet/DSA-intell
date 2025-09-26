package stack;

import java.util.Scanner;
import java.util.Stack;

public class input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack <Integer>st = new Stack();
        //
        System.out.println("numbers to be entered");
        int n = sc.nextInt();
        System.out.println("enter number");
        for (int i = 0; i <= n; i++) {
            int x=sc.nextInt();
            st.push(x);


        }
        System.out.println(st);
    }
}
