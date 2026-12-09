// Task 7: Array Operations

const numbers = [12, 5, 8, 21, 3];
console.log(`Array: [${numbers.join(", ")}]`);

// --- 1. Sum of all elements (reduce) ---
// reduce carries a running total (acc) through the array, starting at 0
const sum = numbers.reduce((acc, num) => acc + num, 0);
console.log(`Sum: ${sum}`); // 49

// --- 2. Largest element ---
// Start with the first element, then replace it whenever a bigger value appears
let largest = numbers[0];
for (const num of numbers) {
  if (num > largest) {
    largest = num;
  }
}
console.log(`Largest: ${largest}`); // 21

// --- 3. Even numbers only (filter) ---
// filter keeps the items whose callback returns true
const evens = numbers.filter(num => num % 2 === 0);
console.log(`Even numbers: [${evens.join(", ")}]`); // [12, 8]
