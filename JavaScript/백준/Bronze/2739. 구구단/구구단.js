const n = Number(require(`fs`).readFileSync(0, `utf8`));

const lines = [];
for(let i = 1; i <= 9; i++)
	lines.push(`${n} * ${i} = ${n * i}`);

console.log(lines.join(`\n`));