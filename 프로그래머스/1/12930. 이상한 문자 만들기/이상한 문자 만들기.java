class Solution {
    public String solution(String s) {
       String answer = "";
        int count = 1;
        for(char a : s.toCharArray()){
            if(count %2 == 0)
                answer += Character.toLowerCase(a);
            else
                answer += Character.toUpperCase(a);
            count++;
              if( a == ' ')
                count =1;
        }
        return answer;
    }
}