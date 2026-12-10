// Four callback functions
function addition(a, b) {
  return a + b;
}

function subtraction(a, b) {
  return a - b;
}

function multiplication(a, b) {
  return a * b;
}

function division(a, b) {
  if (b === 0) return "Cannot divide by zero";
  return a / b;
}

// Higher-order function: takes two numbers and a callback
function calculate(a, b, operation) {
  return operation(a, b);
}

// Passing each function one by one
console.log(calculate(20, 10, addition));        // 30
console.log(calculate(20, 10, subtraction));     // 10
console.log(calculate(20, 10, multiplication));  // 200
console.log(calculate(20, 10, division));        // 2
