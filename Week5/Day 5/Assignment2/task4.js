// Task 4: Create a Promise - Check Stock

let stock = { pen: 10, book: 3, bag: 0 };

function checkStock(item, qty) {
    return new Promise(function (resolve, reject) {
        setTimeout(function () {
            if (stock[item] >= qty) {
                resolve(qty + " " + item + "(s) available");
            } else {
                reject(new Error("Out of stock: " + item));
            }
        }, 1000);
    });
}

console.log("Checking stock...");

checkStock("pen", 5)
    .then(function (result) {
        console.log(result);
    })
    .catch(function (error) {
        console.log(error.message);
    })
    .finally(function () {
        console.log("Stock check complete");
    });

checkStock("book", 5)
    .then(function (result) {
        console.log(result);
    })
    .catch(function (error) {
        console.log(error.message);
    })
    .finally(function () {
        console.log("Stock check complete");
    });

checkStock("bag", 1)
    .then(function (result) {
        console.log(result);
    })
    .catch(function (error) {
        console.log(error.message);
    })
    .finally(function () {
        console.log("Stock check complete");
    });

/*
  Output order:
    Checking stock...
    (1 second later)
    5 pen(s) available
    Stock check complete
    Out of stock: book
    Stock check complete
    Out of stock: bag
    Stock check complete

  "Checking stock..." prints first because it is normal synchronous code.
  checkStock() does not wait; it starts a timer and returns a Promise right away.
  After 1 second the three timers finish in the order they were started
  (pen, book, bag), and each one's then/catch and finally run before the next
  timer. book fails because only 3 are in stock, bag fails because stock is 0.
*/