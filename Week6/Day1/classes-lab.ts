// TASK 1
class Book{
    title : string = "";
    author : string = "";



    constructor (title: string, author:string){
        this.author = author;
        this.title = title;
        }

    getInfo() : string{
        return `${this.title} by ${this.author}`;
    }
}

let p1= new Book("TypeScript Basics", "Asha");
console.log(p1.getInfo());



// TASK 2

class LibraryMember {
    readonly memberId: string = "";
    private borrowedCount: number = 0;
    

    constructor (memberId: string) {
        this.memberId = memberId;
    }

  borrow(): void {
    if (this.borrowedCount >= 3) {
      console.log("Limit reached: you can borrow only 3 books");
      return;
    }
    this.borrowedCount++;
  }

  getBorrowedCount(): number {
    return this.borrowedCount;
  }
}

const member = new LibraryMember("M-101");
member.borrow();
member.borrow();
member.borrow();
member.borrow(); // 4th call prints the limit message

console.log(`${member.memberId} has borrowed ${member.getBorrowedCount()}`);


// Task 3
class Laptop {
  constructor(public brand: string, private price: number) {}

  priceAfterDiscount(percent: number): number {
    return this.price - (this.price * percent) / 100;
  }
}

const dell = new Laptop("Dell", 50000);
console.log(`${dell.brand} after 10% discount: ${dell.priceAfterDiscount(10)}`);


// Task 4
class Result {
  private _score = 0;

  set score(value: number) {
    if (value < 0 || value > 100) {
      console.log(`Invalid score: ${value}`);
      return; 
    }
    this._score = value;
  }

  get grade(): string {
    if (this._score >= 90) return "A";
    if (this._score >= 75) return "B";
    if (this._score >= 50) return "C";
    return "F";
  }
}

const result = new Result();
result.score = 120; 
result.score = 82;  
console.log(`Grade: ${result.grade}`); 


// Task 5
class IdGenerator {
  static nextId = 1;

  static generate(): string {
    return `EMP-${IdGenerator.nextId++}`;
  }
}

const id1 = IdGenerator.generate();
const id2 = IdGenerator.generate();
const id3 = IdGenerator.generate();
console.log(`${id1} ${id2} ${id3}`);


// Task 6
class Employee {
  constructor(public name: string, public salary: number) {}

  describe(): string {
    return `${this.name} earns ₹${this.salary}`;
  }
}

class Manager extends Employee {
  constructor(name: string, salary: number, public teamSize: number) {
    super(name, salary); // must come first
  }

  override describe(): string {
    return `${super.describe()} and manages ${this.teamSize} people`;
  }
}

const ravi = new Employee("Ravi", 40000);
const meera = new Manager("Meera", 90000, 5);
console.log(`${ravi.describe()}`);
console.log(`${meera.describe()}`);


// Task 7
abstract class Vehicle {
  constructor(public name: string) {}

  abstract wheels(): number;

  info(): string {
    return `${this.name} has ${this.wheels()} wheels`;
  }
}

class Car extends Vehicle {
  wheels(): number {
    return 4;
  }
}

class Bike extends Vehicle {
  wheels(): number {
    return 2;
  }
}

const vehicles: Vehicle[] = [new Car("Swift"), new Bike("Pulsar")];
for (const v of vehicles) {
  console.log(`${v.info()}`);
}


// Task 8
interface Payable {
  pay(amount: number): string;
}

class UpiPayment implements Payable {
  constructor(private upiId: string) {}

  pay(amount: number): string {
    return `Paid ₹${amount} using UPI (${this.upiId})`;
  }
}

class CardPayment implements Payable {
  constructor(private lastFour: string) {}

  pay(amount: number): string {
    return `Paid ₹${amount} using card ending ${this.lastFour}`;
  }
}

const payments: Payable[] = [new UpiPayment("asha@okbank"), new CardPayment("4321")];
for (const p of payments) {
  console.log(`${p.pay(500)}`);
}