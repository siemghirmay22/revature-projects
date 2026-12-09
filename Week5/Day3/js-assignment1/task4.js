// Task 4: Grade Calculator (if...else if ladder)

function getGrade(marks) {
  // Validate input: marks must be a number between 0 and 100
  if (typeof marks !== "number" || marks < 0 || marks > 100) {
    return "Invalid marks";
  }

  if (marks >= 90) {
    return "A";        // 90 and above
  } else if (marks >= 75) {
    return "B";        // 75 to 89
  } else if (marks >= 50) {
    return "C";        // 50 to 74
  } else {
    return "Fail";     // below 50
  }
}

// Test boundary values for each grade range
const testMarks = [95, 90, 89, 75, 74, 50, 49, 0, 105];

for (const marks of testMarks) {
  console.log(`Marks: ${marks} -> Grade: ${getGrade(marks)}`);
}
