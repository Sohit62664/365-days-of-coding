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
