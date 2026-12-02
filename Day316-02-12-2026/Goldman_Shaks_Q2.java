import java.util.Stack;

public class Goldman_Shaks_Q2 {
    public static void main(String[] args) {
        Stack<Character> st = new Stack<>();

        String s = "abcdeeeeeddcbfgfhhht" ;
        int k = 3;

        char [] ch = s.toCharArray();

        for(int i =0 ; i < ch.length ; ){
            char c = ch[i];
            int size = 0 ;
            while(!st.isEmpty() && st.peek()== c){
                size++;
                st.pop();
            }

            st.push(c);
            boolean flag = true;

            while(!st.isEmpty() && i < ch.length && st.peek() == ch[i]){
                size++ ;
                i++;
                flag = false;
            }

            if(size >= k){
                st.pop();
            }else{
                for(int j =0 ; j < size-1 ; j++ ){
                    st.push(c);
                }
            }

            if(flag){
                i++;
            }
        }


        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        sb.reverse();

        System.out.println(sb.toString());
    }
}





//Using Character , Frequency Pattern



import java.util.*;

public class Goldman_Shaks_Q2 {
    public static void main(String[] args) {

        String s = "abcdeeeeeddcbfgfhhht";
        int k = 3;

        Stack<int[]> st = new Stack<>();

        char[] ch = s.toCharArray();
        for (int i = 0; i < s.length();) {
            // char c = ch[i];

            if((!st.isEmpty() && st.peek()[0]!=ch[i]) || st.isEmpty()){
                st.push(new int[]{ch[i], 0});
                // st.peek()[1]++;
            }

            boolean flag = true;
            while (!st.isEmpty() && i < ch.length && st.peek()[0] == ch[i]) {
                st.peek()[1]++;
                i++;
                flag = false;
            }

            if (!st.isEmpty() && st.peek()[1] >= k) {
                st.pop();
            }
            
            if (flag) {
                i++;
            }

        }

        StringBuilder sb = new StringBuilder();

        for (int[] group : st) {
            for (int i = 0; i < group[1]; i++) {
                sb.append((char) group[0]);
            }
        }

        System.out.println(sb);
    }
}
