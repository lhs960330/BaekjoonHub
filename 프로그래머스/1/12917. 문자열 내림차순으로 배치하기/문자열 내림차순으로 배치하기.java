import java.util.Arrays;

class Solution {
    public String solution(String s) {
        char [] a = s.toCharArray();
        Arrays.sort(a);
        char [] b = new char [a.length];
        for(int i = 1; i<= a.length; i++ ){
            b[a.length -i] = a[i-1];
        }
       String answer = new String(b);
        return answer;
    }
}