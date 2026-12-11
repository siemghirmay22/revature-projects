// Task 1: JSON Round Trip

let product = {
    id: 101,
    name: "Wireless Mouse",
    price: 799.99,
    inStock: true,
    tags: ["electronics", "computer", "accessories"],
    createdOn: new Date(),
    discount: undefined,
    getLabel: function () {
        return this.name + " - ₹" + this.price;
    }
};

console.log("Original object:", product);
console.log("Label:", product.getLabel());

// Convert object to JSON string
let jsonString = JSON.stringify(product);
console.log("JSON String: " + jsonString);

// Convert JSON string back to object
let parseData = JSON.parse(jsonString);
console.log("Parsed object:", parseData);

console.log("typeof createdOn after parse: " + typeof parseData.createdOn);

/*
  getLabel()  - removed. JSON can only store data, not functions,
                so JSON.stringify() skips any property that is a function.
  discount    - removed. undefined is not a valid JSON value,
                so JSON.stringify() skips it.
  createdOn   - kept, but it is now a string like "2026-12-11T19:21:00.000Z".
                stringify() turns the Date into a string, and parse() does
                not know it was a date. Use new Date(parseData.createdOn)
                to get a Date object back.
*/