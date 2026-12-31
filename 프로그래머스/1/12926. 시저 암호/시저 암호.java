class Solution {
    public String solution(String s, int n) {
                String answer = "";
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == ' ') {
                answer += c;
            } else if (Character.isUpperCase(c)) {
                int index = upper.indexOf(c);
                answer += upper.charAt((index + n) % 26); 
            } else {
                int index = lower.indexOf(c);
                answer += lower.charAt((index + n) % 26);
            }
        }
        return answer;
    }
}