// 1. ARROW FUNCTIONS (UC – Demonstration)
// Normal Function
function add(a, b) {
    return a + b;
}

// Arrow Function
const addArrow = (a, b) => a + b;

const square = n => n * n;
const greet = () => "Hello ES6";
const isEven = n => n % 2 === 0;

console.log(addArrow(10, 20));
console.log(square(5));
console.log(greet());
console.log(isEven(12));


// 2 . JAVASCRIPT OBJECTS (UC – Demonstration)
const employeeObject = {
    id: 101,
    name: "Raj",
    dailyWage: 160,
    showDetails: () => {
        return "Employee Object Created Successfully";
    }
};

console.log(employeeObject.name);
console.log(employeeObject.showDetails());


// 3 – EMPLOYEE WAGE PROBLEM

const FULL_TIME_WAGE = 160;
const PART_TIME_WAGE = 80;

const dailyWageArray = [160, 80, 160, 0, 160, 80, 160, 0];

// a. Calculate Total Wage
const totalWage = dailyWageArray.reduce((total, wage) => total + wage, 0);
console.log("Total Wage:", totalWage);

// b. Show Day along with Daily Wage
const dayWiseWage = dailyWageArray.map(
    (wage, index) => `Day ${index + 1} : Wage = ${wage}`
);
console.log("Day Wise Wage:", dayWiseWage);

// c. Show Days when Full Time Wage of 160
const fullTimeWageDays = dailyWageArray.filter(wage => wage === FULL_TIME_WAGE);
console.log("Full Time Wage Days:", fullTimeWageDays);

// d. First occurrence of Full Time Wage
const firstFullTimeDay =
    dailyWageArray.findIndex(wage => wage === FULL_TIME_WAGE) + 1;
console.log("First Full Time Wage Day:", firstFullTimeDay);

// e. Check if every element is Full Time Wage
const allFullTime = dailyWageArray.every(wage => wage === FULL_TIME_WAGE);
console.log("Every Day Full Time?", allFullTime);

// f. Check if any Part Time Wage exists
const hasPartTime = dailyWageArray.some(wage => wage === PART_TIME_WAGE);
console.log("Is Part Time Present?", hasPartTime);

// g. Number of days employee worked
const daysWorked = dailyWageArray.filter(wage => wage > 0).length;
console.log("Days Worked:", daysWorked);


// 9. JAVASCRIPT CLASSES (UC 14)
class EmployeePayroll {
    constructor(id, salary, gender, startDate) {
        try {
            if (!/^[1-9]\d*$/.test(id))
                throw "Employee ID must be positive";

            if (!/^[1-9]\d*$/.test(salary))
                throw "Salary must be positive";

            if (!/^[MF]$/.test(gender))
                throw "Gender must be M or F";

            const date = new Date(startDate);
            if (date > new Date())
                throw "Start Date cannot be future date";

            this.id = id;
            this.salary = salary;
            this.gender = gender;
            this.startDate = date;

            console.log("Employee Created Successfully");
        } catch (error) {
            console.error("Validation Error:", error);
        }
    }
}

// Test
new EmployeePayroll(101, 50000, "M", "2024-10-10");

// 4. REGEX – PIN CODE VALIDATION
const pinRegex1 = /^[1-9][0-9]{5}$/;

console.log(pinRegex1.test("400088"));   // true
console.log(pinRegex1.test("A400088"));  // false

// No alphabet at END
console.log(pinRegex1.test("400088B"));  // false

 // UC 3 – Allow space (400 088)

 const pinRegex2 = /^[1-9][0-9]{2}\s?[0-9]{3}$/;

console.log(pinRegex2.test("400088"));   // true
console.log(pinRegex2.test("400 088"));  // true


// 🔹 EMAIL VALIDATION – ALL EMAIL UCs

// Final Email Regex (Covers All Conditions)
const emailRegex =
/^[a-zA-Z0-9]+([._+-][a-zA-Z0-9]+)?@[a-zA-Z0-9]+(\.[a-zA-Z]{2,})+$/;

const validEmails = [
    "abc@yahoo.com",
    "abc-100@yahoo.com",
    "abc.100@yahoo.com",
    "abc111@abc.com",
    "abc-100@abc.net",
    "abc.100@abc.com.au",
    "abc@1.com",
    "abc@gmail.com.com",
    "abc+100@gmail.com"
];

validEmails.forEach(email =>
    console.log(email, emailRegex.test(email))
);

// ❌ Invalid Emails

const invalidEmails = [
    "abc",
    "abc@.com.my",
    "abc123@gmail.a",
    "abc123@.com",
    ".abc@abc.com",
    "abc()*@gmail.com",
    "abc@%*.com",
    "abc..2002@gmail.com",
    "abc.@gmail.com",
    "abc@abc@gmail.com",
    "abc@gmail.com.1a",
    "abc@gmail.com.aa.au"
];

invalidEmails.forEach(email =>
    console.log(email, emailRegex.test(email))
);

