class Solution {
    public String solution(int n) {
        String answer = "";
        char su = '수';
        char bag = '박';
        for(int i =0 ; i < n ; i++){
            if(i %2 == 0)
                answer +=su; 
            else
                answer += bag;
        }
        return answer;
    }
}