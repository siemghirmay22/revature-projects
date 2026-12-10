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
  let result = operation(a,b);
  console.log("result is: "+result) 
}

// Passing each function one by one
calculate(20, 10, addition);        // 30
calculate(20, 10, subtraction);     // 10
calculate(20, 10, multiplication);  // 200
calculate(20, 10, division);        // 2
