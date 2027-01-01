const solution = (k, dungeons) => {

	/** ( 최소 필요 - 소모 )가 큰 던전부터 도는 순서가 가장 유리함 */
	const sorted = [ ...dungeons ].sort((a, b) => (b[0] - b[1]) - (a[0] - a[1]));

	/** left[j] = 던전 j곳을 돈 뒤 남길 수 있는 가장 큰 피로도( -1 은 불가능 ) */
	const left = Array(sorted.length + 1).fill(-1);
	left[0] = k;

	let answer = 0;
	for(const [ need, cost ] of sorted) {
		for(let j = answer; j >= 0; j--) {
			if(left[j] < need) continue;
			left[j + 1] = Math.max(left[j + 1], left[j] - cost);
			if(j === answer) answer++;
		}
	}

	return answer;

}