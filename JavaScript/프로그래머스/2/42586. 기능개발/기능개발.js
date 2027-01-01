const solution = (progresses, speeds) => {
    
	const answer = [];
	let day = 0;
    
	for(let i = 0; i < progresses.length; i++) {
        
		const need = Math.ceil((100 - progresses[i]) / speeds[i]);
        
		if(need > day) {
			day = need;
			answer.push(0);
		}
        
		answer[answer.length - 1]++;

	}
    
	return answer;
    
}