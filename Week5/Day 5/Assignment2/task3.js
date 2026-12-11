// Task 3: Read Nested JSON

let orderJSON = '{"orderId": 1042, "customer": {"name": "Ravi", "city": "Pune"},' +
    '"items": [{"item": "Pen", "price": 20, "qty": 5},' +
    '{"item": "Book", "price": 350, "qty": 2},' +
    '{"item": "Bag", "price": 900, "qty": 1}]}';

// Convert JSON string to object
let order = JSON.parse(orderJSON);

// Customer name and city
console.log("Name: " + order.customer.name);
console.log("City: " + order.customer.city);

// Print each item using map() and a template literal
let itemLines = order.items.map(function (i) {
    return `${i.item} × ${i.qty} = ₹${i.price * i.qty}`;
});
itemLines.forEach(function (line) {
    console.log(line);
});

// Order total using reduce()
let total = order.items.reduce(function (sum, i) {
    return sum + i.price * i.qty;
}, 0);
console.log("Order total: ₹" + total);

// Add status and print formatted JSON
order.status = "PLACED";
console.log(JSON.stringify(order, null, 2));