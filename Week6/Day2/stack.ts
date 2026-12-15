// Generic Stack<T> implementation in TypeScript

class Stack<T> {
  // 1. Private array to store stack elements
  private items: T[] = [];

  // 2. Add an element to the top of the stack
  push(item: T): void {
    this.items.push(item);
  }

  // 3. Remove and return the topmost element (undefined if empty)
  pop(): T | undefined {
    if (this.items.length === 0) {
      return undefined;
    }
    return this.items.pop();
  }

  // 4. Return all elements currently stored in the stack
  display(): T[] {
    return [...this.items]; // return a copy so the private array can't be modified from outside
  }
}

// 5. Create one stack for numbers and another for strings
const numberStack = new Stack<number>();
const stringStack = new Stack<string>();

// 6. Insert elements into both stacks
numberStack.push(10);
numberStack.push(20);
numberStack.push(30);

stringStack.push("Apple");
stringStack.push("Banana");
stringStack.push("Cherry");

// Display their contents
console.log("Number Stack:", numberStack.display());
console.log("String Stack:", stringStack.display());

// Remove one element from the number stack
const removed = numberStack.pop();
console.log("Popped from Number Stack:", removed);
console.log("Number Stack after pop:", numberStack.display());

// Popping from an empty stack returns undefined
const emptyStack = new Stack<boolean>();
console.log("Pop from empty stack:", emptyStack.pop());