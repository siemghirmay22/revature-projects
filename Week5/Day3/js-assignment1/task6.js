// Task 6: Reverse a String (without .reverse() or .split())

function reverseString(str) {
  let reversed = ""; // a new string, so the original stays unchanged

  // Loop backwards: start at the last index and move down to 0
  for (let i = str.length - 1; i >= 0; i--) {
    reversed += str[i]; // add each character to the end of the result
  }

  return reversed;
}

const original = "hello";
console.log(`Original: ${original}`);
console.log(`Reversed: ${reverseString(original)}`); // "olleh"
