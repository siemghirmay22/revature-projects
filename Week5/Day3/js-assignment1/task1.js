// Task 1: Calculate Simple Interest
// Formula: SI = (P × R × T) / 100

const principal = 10000; // P: the starting amount of money
const rate = 5;          // R: annual interest rate in percent
const time = 3;          // T: time period in years

// Calculate simple interest using the formula
const simpleInterest = (principal * rate * time) / 100;

// Total amount = principal + interest earned
const totalAmount = principal + simpleInterest;

console.log(`Principal: ${principal}`);
console.log(`Rate: ${rate}%`);
console.log(`Time: ${time} years`);
console.log(`Simple Interest: ${simpleInterest}`);
console.log(`Total Amount: ${totalAmount}`);
