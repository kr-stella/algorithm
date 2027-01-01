import java.util.Arrays;

class Solution {
	public int[] solution(int[] progresses, int[] speeds) {
        
		int[] answer = new int[progresses.length];
		int count = 0;
		int day = 0;
        
		for(int i = 0; i < progresses.length; i++) {
            
			int need = (99 - progresses[i] + speeds[i]) / speeds[i];
            
			if(need > day) {
				day = need;
				count++;
			}
            
			answer[count - 1]++;
            
		}
        
		return Arrays.copyOf(answer, count);
        
	}
}