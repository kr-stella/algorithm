const [ h, m ] = require(`fs`).readFileSync(0, `utf8`).trim().split(/\s+/).map(Number);

/** 하루( 1440분 )를 더해 두면 자정 앞으로 넘어가도 음수가 되지 않는다 */
const time = (h * 60 + m - 45 + 1440) % 1440;
console.log(`${Math.floor(time / 60)} ${time % 60}`);