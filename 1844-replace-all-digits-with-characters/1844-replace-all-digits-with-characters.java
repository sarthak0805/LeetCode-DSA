class Solution {
    public static char shift(char ch, char digit){
        int dig = digit - '0';
        char c = (char)(ch + dig);
        return c;
    }
    public String replaceDigits(String s) {
        Stack<Character> st = new Stack<>();
        int n = s.length();
        for(int i = 0; i < n; i++){
            char c = s.charAt(i);
            if(Character.isDigit(c)){
                if(!st.isEmpty())
                {char ch = shift(st.peek(),c);
                st.push(ch);}
            }
            else st.push(c);
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}