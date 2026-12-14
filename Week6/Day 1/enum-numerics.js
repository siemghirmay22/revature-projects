var Rolls;
(function (Rolls) {
    Rolls[Rolls["Admin"] = 0] = "Admin";
    Rolls[Rolls["Manager"] = 1] = "Manager";
    Rolls[Rolls["QA"] = 2] = "QA";
    Rolls[Rolls["Developer"] = 3] = "Developer";
    Rolls[Rolls["User"] = 4] = "User";
})(Rolls || (Rolls = {}));
;
console.log(Rolls.Admin); // Output: 0
console.log(Rolls.Manager); // Output: 1
console.log(Rolls.QA); // Output: 2
console.log(Rolls.Developer); // Output: 3
console.log(Rolls.User); // Output: 4
