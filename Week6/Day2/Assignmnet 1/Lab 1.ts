export {};

let student: [number, string, number] = [101, "Amit", 85];

console.log(`Student ID: ${student[0]}`);
console.log(`Student Name: ${student[1]}`);
console.log(`Marks: ${student[2]}`);

const [id, name, marks] = student;
console.log(`Student Name in Uppercase: ${name.toUpperCase()}`);