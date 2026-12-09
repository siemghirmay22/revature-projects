# JavaScript Basics Assignment Prompts

## Task 1: Calculate Simple Interest
Write a Node.js program called `task1.js` that computes simple interest with the formula SI = (P × R × T) / 100. Pick sample values for principal, rate and time, then log the simple interest and the total amount (P + SI). Comment each step.

## Task 2: Even or Odd
Here is an example of the coding style I want:

```js
// Check if a number is positive
const n = -4;
if (n > 0) {
  console.log(`${n} is positive`);
} else {
  console.log(`${n} is not positive`);
}
```

Using that same style (a commented `const`, an `if...else`, and a template-literal log), write `task2.js` to check whether a number is even or odd with the modulus operator.

## Task 3: Largest of Three Numbers
Write `task3.js` with a function that returns the largest of three numbers using only `if...else` (no `Math.max`). It should behave like these examples:

- `findLargest(4, 9, 2)` → `Largest number is 9`
- `findLargest(15, 3, 7)` → `Largest number is 15`
- `findLargest(6, 6, 1)` → `Largest number is 6`

Run all three examples and comment the comparison logic.

## Task 4: Grade Calculator
Write `task4.js` with a function that turns marks (0–100) into a grade using an `if...else if` ladder: 90+ is A, 75–89 is B, 50–74 is C, below 50 is Fail. Reject marks outside 0–100, and test it on boundary values like 90, 89, 75, 74, 50 and 49. Comment each branch.

## Task 5: Factorial of a Number
I need `task5.js` with a function `factorial(n)` that uses a loop. Before writing code, think step by step:
1. What does factorial mean, and what is 0!?
2. Which inputs are invalid (negative numbers, decimals)?
3. What should the loop's starting value, stopping condition and running result be?

Show that reasoning, then write the final code with comments matching each step. Test it with 0, 5 and -3.

## Task 6: Reverse a String
Write `task6.js` with a function `reverseString(str)`.

Must:
- Use a `for` loop that goes from the last index down to 0
- Build and return a new string
- Log the original and reversed values for `"hello"`

Must not:
- Use `.reverse()`, `.split()` or convert the string to an array
- Change the original string

Comment why the loop runs backwards.

## Task 7: Array Operations
Write `task7.js` for the array `[12, 5, 8, 21, 3]`. Work through it step by step:
1. First, get the sum of all elements with `reduce()` and explain what the accumulator does.
2. Next, find the largest element by looping and keeping a running maximum.
3. Finally, use `filter()` to build a new array of only the even numbers.

Log the original array and each result, with a comment header above each section.

## Task 8: Count Vowels
Write `task8.js` with a function `countVowels(text)` that returns the number of vowels (a, e, i, o, u). It must work like these examples:

- `countVowels("Hello World")` → `3`
- `countVowels("JAVASCRIPT")` → `3`
- `countVowels("")` → `0`

Make sure uppercase letters count and spaces don't. Log each example and comment the approach.

## Task 9: Student Object
Here is an example of an object with a method:

```js
const book = {
  title: "Clean Code",
  pages: [120, 150, 95],
  getTotalPages() {
    return this.pages.reduce((sum, p) => sum + p, 0);
  }
};
console.log(`Title: ${book.title}`);
console.log(`Total Pages: ${book.getTotalPages()}`);
```

Following the same pattern, write `task9.js` with a `student` object that has `name` ("Siem Ghirmay"), `rollNo`, and `marks` (an array of 3 subject marks), plus a `getAverage()` method that returns the average mark. Print the name, roll number, marks and the average to 2 decimal places.

## Task 10: Employee and PermanentEmployee
Write `task10.js` showing class inheritance in JavaScript.

Must:
- Have a class `Employee` with a constructor for `name`, `id` and `salary`, and a `displayDetails()` method
- Have a class `PermanentEmployee` that `extends Employee`, takes an extra `bonus`, and calls `super(name, id, salary)` before using `this`
- Override `displayDetails()` in `PermanentEmployee`: call `super.displayDetails()`, then print the bonus and total salary (salary + bonus)
- Create one object of each class and call `displayDetails()` on both

Must not:
- Copy the parent's print statements into the child class

Comment where inheritance and overriding happen.
