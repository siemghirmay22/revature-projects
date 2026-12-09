// Task 10: Employee and PermanentEmployee (Inheritance)

// Parent class
class Employee {
  constructor(name, id, salary) {
    this.name = name;
    this.id = id;
    this.salary = salary;
  }

  displayDetails() {
    console.log(`Name: ${this.name}`);
    console.log(`ID: ${this.id}`);
    console.log(`Salary: ${this.salary}`);
  }
}

// Child class: inherits name, id, salary and displayDetails() from Employee
class PermanentEmployee extends Employee {
  constructor(name, id, salary, bonus) {
    super(name, id, salary); // must call the parent constructor before using `this`
    this.bonus = bonus;      // new property only permanent employees have
  }

  // Override: reuse the parent's output, then add the bonus and total
  displayDetails() {
    super.displayDetails();
    console.log(`Bonus: ${this.bonus}`);
    console.log(`Total Salary: ${this.salary + this.bonus}`);
  }
}

// Create one object of each class
const emp = new Employee("Alice", "E101", 50000);
const permEmp = new PermanentEmployee("Bob", "E102", 60000, 10000);

console.log("--- Employee ---");
emp.displayDetails();

console.log("--- Permanent Employee ---");
permEmp.displayDetails(); // calls the overridden version
