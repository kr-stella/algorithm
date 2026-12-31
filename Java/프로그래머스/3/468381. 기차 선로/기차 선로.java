import java.util.Arrays;

class Solution {

	/** NEXT[들어온 방향][선로 번호] = 나가는 방향( 0 위, 1 오른쪽, 2 아래, 3 왼쪽, -1 못 들어감 ) */
	static final int[][] NEXT = {
		{ -1, -1, 0, 0, -1, -1, 1, 3 },
		{ -1, 1, -1, 1, 0, -1, -1, 2 },
		{ -1, -1, 2, 2, 3, 1, -1, -1 },
		{ -1, 3, -1, 3, -1, 0, 2, -1 }
	};

	int[] board, step;
	int end;

	public int solution(int[][] grid) {

		int n = grid.length;
		int m = grid[0].length;
		int w = m + 2;
		step = new int[] { -w, 1, w, -1 };
		end = n * w + m;

		/** 격자 둘레를 장애물( -1 )로 감싼 1차원 판 - 범위 검사를 장애물 검사 하나로 합친다 */
		board = new int[(n + 2) * w];
		Arrays.fill(board, -1);
		/** 지나야 할 횟수 - 3번은 가로, 세로로 한 번씩 두 번 지나야 네 방향이 모두 이어진다 */
		int need = 0;
		for(int r = 0; r < n; r++) {
			for(int c = 0; c < m; c++) {
				int track = grid[r][c];
				board[(r + 1) * w + c + 1] = track;
				if(track > 0) need += track == 3 ? 2 : 1;
			}
		}

		return move(w + 1, 1, need);

	}

	int move(int p, int dir, int left) {

		int track = board[p];
		if(track == -1) return 0;
		if(track > 0) {
			int next = NEXT[dir][track];
			if(next == -1) return 0;
			if(p == end) return left == 1 ? 1 : 0;
			return move(p + step[next], next, left - 1);
		}

		int count = 0;
		for(int t = 1; t <= 7; t++) {
			int next = NEXT[dir][t];
			if(next == -1) continue;
			/** 3번 옆이 벽이나 장애물이면 네 방향이 이어질 수 없으니 놓지 않는다 */
			if(t == 3 && isBlocked(p)) continue;
			board[p] = t;
			count += move(p + step[next], next, t == 3 ? left + 1 : left);
		}
		board[p] = 0;
		return count;

	}

	boolean isBlocked(int p) {

		for(int s : step) if(board[p + s] == -1) return true;
		return false;

	}

}