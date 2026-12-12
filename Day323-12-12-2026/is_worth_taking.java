import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    static boolean is_worth_taking(String s) {
        // Write your code here.
        // Return true if s contains at least one of the eight markers, else false.
        if(s.charAt(0) == 'f') return true;

        if(s.length() == 1) return false ;

        for(int i = 1 ; i< s.length() ; i++){
            char p = s.charAt(i-1);
            char c = s.charAt(i);

            if(p=='f' || c== 'f'){
                return true;
            }

            String check = p+c ;


            if(check.equals("co") || check.equals("ha") || check.equals("he") || check.equals("ke") || check.equals("ok") check.equals("sc") || check.equals("po")){
                return true;
            }
        }

        return false ;
        throw new UnsupportedOperationException("is_worth_taking is not implemented");
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = null, line;
        while ((line = br.readLine()) != null) {
            String t = line.trim();
            if (!t.isEmpty()) { s = t; break; }
        }
        if (s == null) return;
        System.out.print(is_worth_taking(s) ? "YES\n" : "NO\n");
    }
}
