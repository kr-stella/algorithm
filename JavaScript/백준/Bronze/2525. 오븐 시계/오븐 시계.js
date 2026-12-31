const [ a, b, c ] = require(`fs`).readFileSync(0, `utf8`).trim().split(/\s+/).map(Number);

const time = (a * 60 + b + c) % 1440;
console.log(`${Math.floor(time / 60)} ${time % 60}`);