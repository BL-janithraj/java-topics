// Array Demonstration
let arr = [10, "JavaScript", true, 25.5];
console.log(arr);
console.log("First element:", arr[0]);
console.log("Length:", arr.length);


// 1. Generate 10 Random 3-Digit Numbers

function secondLargestSmallest(arr) {
    let largest = -Infinity, secondLargest = -Infinity;
    let smallest = Infinity, secondSmallest = Infinity;

    for (let num of arr) {
        if (num > largest) {
            secondLargest = largest;
            largest = num;
        } else if (num > secondLargest && num !== largest) {
            secondLargest = num;
        }

        if (num < smallest) {
            secondSmallest = smallest;
            smallest = num;
        } else if (num < secondSmallest && num !== smallest) {
            secondSmallest = num;
        }
    }

    console.log("2nd Largest:", secondLargest);
    console.log("2nd Smallest:", secondSmallest);
}

// Generate random numbers
let numbers = [];
for (let i = 0; i < 10; i++) {
    numbers.push(Math.floor(Math.random() * 900) + 100);
}

console.log("Array:", numbers);
secondLargestSmallest(numbers);

// 2. Find 2nd Largest & 2nd Smallest WITH SORTING
let sortedArray = [...numbers].sort((a, b) => a - b);
console.log("Sorted Array:", sortedArray);
console.log("2nd Smallest:", sortedArray[1]);
console.log("2nd Largest:", sortedArray[sortedArray.length - 2]);


// 3. Prime Factorization Stored in Array

function primeFactors(n) {
    let factors = [];

    for (let i = 2; i <= n; i++) {
        while (n % i === 0) {
            factors.push(i);
            n = n / i;
        }
    }
    return factors;
}

let number = 315;
console.log("Prime Factors:", primeFactors(number));

//4. Sum of Three Integers Equals ZERO
function sumOfThreeZero(arr) {
    let result = [];

    for (let i = 0; i < arr.length - 2; i++) {
        for (let j = i + 1; j < arr.length - 1; j++) {
            for (let k = j + 1; k < arr.length; k++) {
                if (arr[i] + arr[j] + arr[k] === 0) {
                    result.push([arr[i], arr[j], arr[k]]);
                }
            }
        }
    }
    return result;
}

let nums = [-1, 0, 1, 2, -2, -3, 3];
console.log("Triplets:", sumOfThreeZero(nums));


// 5. Repeated Digits (0–100) Like 11, 22, 33

let repeatedDigits = [];

for (let i = 10; i <= 100; i++) {
    let str = i.toString();
    if (str.length === 2 && str[0] === str[1]) {
        repeatedDigits.push(i);
    }
}

console.log("Repeated Digits:", repeatedDigits);


// 6. MAP (Dictionary)
// Map Demonstration

let map = new Map();
map.set("name", "JavaScript");
map.set("version", "ES6");

console.log(map.get("name"));
console.log(map.size);


// MAP PRACTICE PROBLEMS

//1. Dice Roll Simulation (Till Any Number Reaches 10)

let diceMap = new Map();

while (true) {
    let roll = Math.floor(Math.random() * 6) + 1;
    diceMap.set(roll, (diceMap.get(roll) || 0) + 1);

    if (diceMap.get(roll) === 10) break;
}

console.log("Dice Results:", diceMap);

// Find max & min
let maxNum, minNum;
let max = -Infinity, min = Infinity;

for (let [key, value] of diceMap) {
    if (value > max) {
        max = value;
        maxNum = key;
    }
    if (value < min) {
        min = value;
        minNum = key;
    }
}

console.log("Max Occurred Number:", maxNum);
console.log("Min Occurred Number:", minNum);

// 2. Birth Month of 50 Individuals (Year 92–93)
let birthMap = new Map();
let months = ["Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"];

for (let i = 1; i <= 50; i++) {
    let month = months[Math.floor(Math.random() * 12)];
    birthMap.set(month, (birthMap.get(month) || 0) + 1);
}

console.log("Birth Month Distribution:");
for (let [month, count] of birthMap) {
    console.log(month, ":", count);
}


// 2nd file problems
// ARRAY DEMONSTRATION
let sampleArray = [100, "JS", true, 50.5];
console.log(sampleArray);
console.log("Index 0:", sampleArray[0]);
console.log("Length:", sampleArray.length);

//UC 6 – Store Daily Wage and Total Wage in an Array
const IS_FULL_TIME = 1;
const IS_PART_TIME = 2;
const FULL_TIME_HOURS = 8;
const PART_TIME_HOURS = 4;
const WAGE_PER_HOUR = 20;
const NUM_OF_WORKING_DAYS = 20;

// Function to get working hours

function getWorkingHours(empCheck) {
    switch (empCheck) {
        case IS_FULL_TIME:
            return FULL_TIME_HOURS;
        case IS_PART_TIME:
            return PART_TIME_HOURS;
        default:
            return 0;
    }
}

// Store Daily Wage in Array
let dailyWageArray = [];
let totalWage = 0;

for (let day = 1; day <= NUM_OF_WORKING_DAYS; day++) {
    let empCheck = Math.floor(Math.random() * 3);
    let hours = getWorkingHours(empCheck);
    let dailyWage = hours * WAGE_PER_HOUR;

    dailyWageArray.push(dailyWage);
    totalWage += dailyWage;
}

console.log("Daily Wage Array:", dailyWageArray);
console.log("Total Wage:", totalWage);

// a. Calculate Total Wage (forEach / reduce)
let totalWageForEach = 0;
dailyWageArray.forEach(wage => totalWageForEach += wage);
console.log("Total Wage (forEach):", totalWageForEach);


// b. reduce
let totalWageReduce = dailyWageArray.reduce((sum, wage) => sum + wage, 0);
console.log("Total Wage (reduce):", totalWageReduce);

// b. Show Day with Daily Wage (map)
let dayWithWage = dailyWageArray.map(
    (wage, index) => `Day ${index + 1} = ${wage}`
);
console.log(dayWithWage);

// c. Show Days when Full Time Wage (160) was earned (filter)
let fullTimeDays = dayWithWage.filter(day => day.includes("160"));
console.log("Full Time Wage Days:", fullTimeDays);

// d. First occurrence of Full Time Wage (find)

let firstFullTimeDay = dayWithWage.find(day => day.includes("160"));
console.log("First Full Time Wage Day:", firstFullTimeDay);

// e. Check if Every Element is Full Time Wage
let isAllFullTime = dailyWageArray.every(wage => wage === 160);
console.log("All Days Full Time?", isAllFullTime);

// f. Check if there is any Part Time Wage
let hasPartTime = dailyWageArray.some(wage => wage === 80);
console.log("Any Part Time Wage?", hasPartTime);

// g. Find Number of Days Employee Worked

let workedDays = dailyWageArray.filter(wage => wage > 0).length;
console.log("Number of Days Worked:", workedDays);

// MAP DEMONSTRATION
let demoMap = new Map();
demoMap.set(1, "Monday");
demoMap.set(2, "Tuesday");
console.log(demoMap.get(1));

// Store Daily Wage in Map
let dailyWageMap = new Map();
let totalEmpWage = 0;

for (let day = 1; day <= NUM_OF_WORKING_DAYS; day++) {
    let empCheck = Math.floor(Math.random() * 3);
    let hours = getWorkingHours(empCheck);
    let wage = hours * WAGE_PER_HOUR;

    dailyWageMap.set(day, wage);
    totalEmpWage += wage;
}


// console.log("Day Wise Wage:");
for (let [day, wage] of dailyWageMap) {
    console.log(`Day ${day} = ${wage}`);
}

console.log("Total Wage using Map:", totalEmpWage);



