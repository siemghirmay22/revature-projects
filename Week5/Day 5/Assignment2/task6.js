// Task 6: Fetch GET - User Directory

function loadUsers() {
    let result = document.getElementById("result");
    result.textContent = "Loading...";

    fetch("https://jsonplaceholder.typicode.com/users")
        .then(function (response) {
            if (!response.ok) {
                throw new Error("Request failed: " + response.status);
            }
            // convert response to json
            return response.json();
        })
        .then(function (data) {
            result.textContent = "";

            data.forEach(function (user) {
                // create a card for each user
                let card = document.createElement("div");
                card.style.border = "1px solid gray";
                card.style.margin = "10px";
                card.style.padding = "10px";

                let name = document.createElement("h3");
                name.textContent = user.name;

                let email = document.createElement("p");
                email.textContent = "Email: " + user.email;

                let city = document.createElement("p");
                city.textContent = "City: " + user.address.city;

                card.appendChild(name);
                card.appendChild(email);
                card.appendChild(city);
                result.appendChild(card);
            });
            console.log("Success");
        })
        .catch(function (error) {
            console.log("Error: " + error.message);
            result.textContent = "Error loading users: " + error.message;
        });
}