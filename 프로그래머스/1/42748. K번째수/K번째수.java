import java.util.Arrays;
class Solution {
    public int[] solution(int[] array, int[][] commands) {
         int[] answer = new int[commands.length];

        for (int i = 0; i < commands.length; i++) {
            int start = commands[i][0] - 1;
            int end = commands[i][1];
            int index = commands[i][2] - 1;
            if (start != end - 1) {
                int[] arrayCopy = Arrays.copyOfRange(array, start, end);
                Arrays.sort(arrayCopy);
                answer[i] = arrayCopy[index];
            } else
                answer[i] = array[start];

        }
        return answer;
    }
}