package Stack;

import java.util.Stack;

public class st {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        System.out.println(st);
        st.push(1);
        st.push(2);
        //st.push(3);
        //
        System.out.println(st.peek());
        st.push(3);
        st.push(4);
        System.out.println(st);
        System.out.println(st.size());
        st.pop();
        while(st.size()>1){
            st.pop();
        }
        System.out.println(st);
    }
}
