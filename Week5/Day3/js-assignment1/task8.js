// Task 8: Count Vowels

function countVowels(text) {
  const vowels = "aeiou";
  let count = 0;

  // Convert to lowercase so uppercase vowels (A, E, ...) are counted too
  const lower = text.toLowerCase();

  // Check each character; spaces and punctuation aren't in "aeiou", so they're skipped
  for (const ch of lower) {
    if (vowels.includes(ch)) {
      count++;
    }
  }

  return count; // an empty string returns 0
}

console.log(`"Hello World" has ${countVowels("Hello World")} vowels`); // 3
console.log(`"JAVASCRIPT" has ${countVowels("JAVASCRIPT")} vowels`);   // 3
console.log(`"" has ${countVowels("")} vowels`);                       // 0
