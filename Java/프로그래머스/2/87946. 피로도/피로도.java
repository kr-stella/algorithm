import java.util.Arrays;

class Solution {
	public int solution(int k, int[][] dungeons) {

		/** ( 최소 필요 - 소모 )가 큰 던전부터 도는 순서가 가장 유리함 */
		Arrays.sort(dungeons, (a, b) -> (b[0] - b[1]) - (a[0] - a[1]));

		/** left[j] = 던전 j곳을 돈 뒤 남길 수 있는 가장 큰 피로도( -1 은 불가능 ) */
		int[] left = new int[dungeons.length + 1];
		Arrays.fill(left, -1);
		left[0] = k;

		int answer = 0;
		for(int[] dungeon : dungeons) {
			for(int j = answer; j >= 0; j--) {
				if(left[j] < dungeon[0]) continue;
				left[j + 1] = Math.max(left[j + 1], left[j] - dungeon[1]);
				if(j == answer) answer++;
			}
		}

		return answer;

	}
}