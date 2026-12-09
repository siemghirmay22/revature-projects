// Task 5: Factorial of a Number (using a loop)
// n! = n × (n-1) × ... × 1, and 0! = 1

function factorial(n) {
  // Step 1: factorial is only defined for non-negative integers
  if (!Number.isInteger(n) || n < 0) {
    return "Invalid input: n must be a non-negative integer";
  }

  // Step 2: start the result at 1 (this also covers 0! = 1 and 1! = 1)
  let result = 1;

  // Step 3: multiply result by every number from 2 up to n
  for (let i = 2; i <= n; i++) {
    result *= i;
  }

  return result;
}

console.log(`Factorial of 0 is ${factorial(0)}`);   // 1
console.log(`Factorial of 5 is ${factorial(5)}`);   // 120
console.log(`Factorial of -3: ${factorial(-3)}`);   // invalid
