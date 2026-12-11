// Task 2: Valid or Invalid JSON?

function isValidJSON(text) {
    try {
        JSON.parse(text);
        return true;
    } catch (error) {
        console.log("Error: " + error.message);
        return false;
    }
}

// Valid
console.log(isValidJSON('{"name": "Asha", "age": 25}'));

// Invalid - JSON needs double quotes, single quotes are not allowed
console.log(isValidJSON("{'name': 'Asha'}"));

// Invalid - trailing comma after the last value is not allowed
console.log(isValidJSON('{"name": "Asha", "age": 25,}'));

// Valid - an array is valid JSON
console.log(isValidJSON('[1, 2, 3]'));

// Invalid - keys must be in double quotes
console.log(isValidJSON('{name: "Asha"}'));