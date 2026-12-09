// Task 9: Student Object

// Student object with properties and a method
const student = {
  name: "Siem Ghirmay",
  rollNo: 101,
  marks: [85, 92, 78], // marks for 3 subjects

  // Returns the average of the marks array
  getAverage() {
    // `this` refers to the student object, since the method is called as student.getAverage()
    const total = this.marks.reduce((sum, mark) => sum + mark, 0);
    return total / this.marks.length;
  }
};

// Print the student's details
console.log(`Name: ${student.name}`);
console.log(`Roll No: ${student.rollNo}`);
console.log(`Marks: ${student.marks.join(", ")}`);
console.log(`Average: ${student.getAverage().toFixed(2)}`);
