class Solution {
    public int solution(String t, String p) {
  int answer = 0;
        long numberP = Long.parseLong(p);
        long numberT = 0;
        for (int i = 0; i < t.length() - p.length() + 1; i++) {
            numberT = Long.parseLong(t.substring(i, i + p.length()));

            if (numberT <= numberP) {
                answer++;
            }
        }
        return answer;
    }
}