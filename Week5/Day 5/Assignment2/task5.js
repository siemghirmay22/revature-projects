// Task 5: Promise Chaining - Checkout Flow

function login(username) {
    return new Promise(function (resolve, reject) {
        setTimeout(function () {
            if (username === "") {
                reject("Login failed: username is empty");
            } else {
                console.log("Logged in as " + username);
                resolve({ id: 1, name: username });
            }
        }, 500);
    });
}

function getCart(user) {
    return new Promise(function (resolve) {
        setTimeout(function () {
            console.log("Getting cart for user " + user.id);
            resolve([
                { item: "Pen", price: 20, qty: 5 },
                { item: "Book", price: 350, qty: 2 },
                { item: "Bag", price: 900, qty: 1 }
            ]);
        }, 500);
    });
}

function placeOrder(cart) {
    return new Promise(function (resolve) {
        setTimeout(function () {
            console.log("Placing order");
            let total = cart.reduce(function (sum, c) {
                return sum + c.price * c.qty;
            }, 0);
            resolve("Receipt: " + cart.length + " items, total ₹" + total);
        }, 500);
    });
}

function checkout(username) {
    return login(username)
        .then(function (user) {
            return getCart(user);
        })
        .then(function (cart) {
            return placeOrder(cart);
        })
        .then(function (receipt) {
            console.log(receipt);
        })
        .catch(function (error) {
            console.log(error);
        });
}

// Run with a valid username, then with an empty one
checkout("Asha").then(function () {
    checkout("");
});

/*
  With "" only "Login failed: username is empty" is printed.
  When login() rejects, the remaining .then() steps (getCart, placeOrder)
  are skipped and the chain jumps straight to .catch().
*/