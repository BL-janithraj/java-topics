//...........Min & Max of 5 Random 3-Digit Numbers..............

let min = 999, max = 100;

for (let i = 1; i <= 5; i++) {
    let num = Math.floor(Math.random() * 900) + 100;
    console.log("Number:", num);

    if (num < min) min = num;
    if (num > max) max = num;
}

console.log("Min =", min);
console.log("Max =", max);


//..........Day & Month Range (March 20 – June 20).................

let day = 15;
let month = 4;

let result =
    (month === 3 && day >= 20) ||
    (month === 4 || month === 5) ||
    (month === 6 && day <= 20);

console.log(result);


//..............Leap Year Check....................
let year = 2024;
if (year >= 1000 && ((year % 4 === 0 && year % 100 !== 0) || year % 400 === 0))
    console.log("Leap Year");
else
    console.log("Not a Leap Year");


//.............Coin Toss Simulation..................
console.log(Math.random() < 0.5 ? "Heads" : "Tails");


//.............Number to Word Conversion (0-2)..................
let n = 3;
if (n === 0) console.log("Zero");
else if (n === 1) console.log("One");
else if (n === 2) console.log("Two");
else console.log("Invalid");

//.............Day Number to Day Name Conversion (1-2)..................
let dayNum = 2;
if (dayNum === 1) console.log("Sunday");
else if (dayNum === 2) console.log("Monday");
else console.log("Invalid");

// Unit / Ten / Hundred Conversion
let num = 100;
if (num === 1) console.log("Unit");
else if (num === 10) console.log("Ten");
else if (num === 100) console.log("Hundred");
else console.log("Invalid");

// Arithmetic Operations (Max & Min)
let a = 5, b = 3, c = 2;

let results = [
    a + b * c,
    a % b + c,
    c + a / b,
    a * b + c
];

let mins = results[0], maxs = results[0];

for (let r of results) {
    if (r < mins) mins = r;
    if (r > maxs) maxs = r;
}

console.log("Mins =", mins);
console.log("Maxs =", maxs);


// 1️⃣ Digit to Word (Switch)


let digit = 1;

switch (digit) {
    case 0: console.log("Zero"); break;
    case 1: console.log("One"); break;
    case 2: console.log("Two"); break;
    default: console.log("Invalid");
}


//Unit Conversion
let choice = 1;
let value = 10;

switch (choice) {
    case 1: console.log(value * 12); break;      // Feet to Inch
    case 2: console.log(value * 0.3048); break;  // Feet to Meter
    case 3: console.log(value / 12); break;      // Inch to Feet
    case 4: console.log(value / 0.3048); break;  // Meter to Feet
    default: console.log("Invalid");
}

// Powers of 2

let s = 5;
let power = 1;

for (let i = 1; i <= s; i++) {
    power *= 2;
    console.log(power);
}

//Harmonic Number
let q = 5;
let sum = 0;

for (let i = 1; i <= q; i++) {
    sum += 1 / i;
}
console.log(sum);


// Prime Check

let nums = 7;
let prime = true;

for (let i = 2; i <= nums / 2; i++) {
    if (nums % i === 0) {
        prime = false;
        break;
    }
}

console.log(prime ? "Prime" : "Not Prime");

// Factorial Calculation
let numss = 5;
let fact = 1;

for (let i = 1; i <= numss; i++) {
    fact *= i;
}

console.log(fact);

// WHILE LOOP

let powers = 1;

while (powers <= 256) {
    console.log(powers);
    powers *= 2;
}

// Flip Coin till 11 Wins
let heads = 0, tails = 0;

while (heads < 11 && tails < 11) {
    Math.random() < 0.5 ? heads++ : tails++;
}

console.log("Heads:", heads, "Tails:", tails);

// Gambler

let money = 100, bets = 0, wins = 0;

while (money > 0 && money < 200) {
    bets++;
    if (Math.random() < 0.5) {
        money++;
        wins++;
    } else {
        money--;
    }
}

console.log("Bets:", bets, "Wins:", wins);


// Temperature Conversion

function toF(c) {
    return (c * 9 / 5) + 32;
}

function toC(f) {
    return (f - 32) * 5 / 9;
}

console.log(toF(0));
console.log(toC(32));


// Prime & Palindrome
function isPrime(n) {
    for (let i = 2; i <= n / 2; i++)
        if (n % i === 0) return false;
    return true;
}

function palindrome(n) {
    let rev = 0;
    while (n > 0) {
        rev = rev * 10 + (n % 10);
        n = Math.floor(n / 10);
    }
    return rev;
}

let ns = 11;
console.log(isPrime(ns) && isPrime(palindrome(ns))
    ? "Prime & Palindrome Prime"
    : "Not Both");


