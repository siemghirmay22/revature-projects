// Task 3: Largest of Three Numbers (using if...else)

function findLargest(a, b, c) {
  let largest;

  // If a is greater than or equal to both others, a is the largest
  if (a >= b && a >= c) {
    largest = a;
  // Otherwise, if b is greater than or equal to c, b is the largest
  } else if (b >= c) {
    largest = b;
  // If neither a nor b won, c must be the largest
  } else {
    largest = c;
  }

  return largest;
}

// Test cases, including a tie (6 and 6)
console.log(`Largest number is ${findLargest(4, 9, 2)}`);  // 9
console.log(`Largest number is ${findLargest(15, 3, 7)}`); // 15
console.log(`Largest number is ${findLargest(6, 6, 1)}`);  // 6
