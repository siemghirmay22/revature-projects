export {};

enum Direction{
    Up,
    Down,
    Left,
    Right,
}

//console.log(Directiom.Up);
//console.log(Directiom.Down);
//console.log(Directiom.Left);
//console.log(Directiom.Right);

enum Priority{
    Low = 1,
    Medium,
    High,
}

enum HttpStatus{
    OK = 200,
    NotFound = 404,
    ServerError = 500,
}

//console.log(Priority.Low);
//console.log(Priority.Medium);
//console.log(Priority.High);
//console.log(HttpStatus.NotFound);

//console.log(Directiom[2]);
//const savedValue = 3; // pretend this came from the database
//console.log(`Saved value ${savedValue} means: ${Priority[savedValue]}`);


function isUrgent(priority: Priority): boolean{
    return priority >= Priority.High;
}
//console.log(isUrgent(Priority.Low), isUrgent(Priority.High));


enum OrderStatus {
    Pending = "PENDING",
    Shipped = "SHIPPED",
    Delivered = "Delivered",

}

let status : OrderStatus = OrderStatus.Pending;
status = OrderStatus.Shipped;
//console.log(status);



function getMessage(s: OrderStatus): string {
    switch (s) {
        case OrderStatus.Pending:
            return "Your order is being prepared";
        case OrderStatus.Shipped:
            return "Your order is on the way";
        case OrderStatus.Delivered:
            return "Your order has arrived";
    }
}

console.log( getMessage(OrderStatus.Shipped));


console.log(Object.values(OrderStatus));
console.log(Object.keys(Direction));
console.log(Object.keys(Direction).filter(key => isNaN(Number(key))));


function toOrderStatus(input: string): OrderStatus | undefined {
    return Object.values(OrderStatus).find(value => value === input);
}

console.log("8.", toOrderStatus("DELIVERED"), toOrderStatus("LOST"));


