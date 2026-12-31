import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	public static void main(String[] args) throws IOException {
        
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int h = Integer.parseInt(st.nextToken());
		int m = Integer.parseInt(st.nextToken());
        
		/** 하루( 1440분 )를 더해 두면 자정 앞으로 넘어가도 음수가 되지 않는다 */
		int time = (h * 60 + m - 45 + 1440) % 1440;
		System.out.println(time / 60 + " " + time % 60);
        
	}
}