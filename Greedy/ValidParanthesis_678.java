package Greedy;

public class ValidParanthesis_678 {
    public boolean checkValidString(String s) {
        // minimum open brackets
        int minOpen = 0;

        // maximum open brackets
        int maxOpen = 0;

        for(char ch: s.toCharArray()) {
            if(ch=='(') {
                minOpen++;
                maxOpen++;
            } else if(ch==')') {
                minOpen--;
                maxOpen--;
            } else {
                // * can be ( or )
                minOpen--;
                maxOpen++;
            }

            if(maxOpen<0) return false;

            if(minOpen<0) minOpen = 0;
        }

        return minOpen == 0;
    }
}
