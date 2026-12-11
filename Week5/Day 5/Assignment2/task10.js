// Task 10: Parallel Requests with Promise.all - User Dashboard

async function getData(url) {
    let response = await fetch(url);
    if (!response.ok) {
        throw new Error("Request failed: " + response.status);
    }
    return response.json();
}

async function showDashboard() {
    let id = document.getElementById("userId").value;
    let result = document.getElementById("result");
    result.textContent = "Loading...";

    let userUrl = "https://jsonplaceholder.typicode.com/users/" + id;
    let postsUrl = "https://jsonplaceholder.typicode.com/posts?userId=" + id;
    let todosUrl = "https://jsonplaceholder.typicode.com/todos?userId=" + id;

    try {
        // All three requests run at the same time
        console.time("Promise.all");
        let data = await Promise.all([
            getData(userUrl),
            getData(postsUrl),
            getData(todosUrl)
        ]);
        console.timeEnd("Promise.all");

        let user = data[0];
        let posts = data[1];
        let todos = data[2];

        result.textContent = "";

        // User name and company
        let name = document.createElement("h3");
        name.textContent = user.name;
        result.appendChild(name);

        let company = document.createElement("p");
        company.textContent = "Company: " + user.company.name;
        result.appendChild(company);

        // Number of posts and first three titles
        let postCount = document.createElement("p");
        postCount.textContent = "Posts: " + posts.length;
        result.appendChild(postCount);

        for (let i = 0; i < 3 && i < posts.length; i++) {
            let postTitle = document.createElement("p");
            postTitle.textContent = (i + 1) + ". " + posts[i].title;
            result.appendChild(postTitle);
        }

        // Todos completed using filter()
        let completed = todos.filter(function (todo) {
            return todo.completed;
        });
        let todoText = document.createElement("p");
        todoText.textContent = "Todos: " + completed.length + " of " + todos.length + " completed";
        result.appendChild(todoText);

        // Same three requests one after another, to compare the time
        console.time("Sequential");
        await getData(userUrl);
        await getData(postsUrl);
        await getData(todosUrl);
        console.timeEnd("Sequential");
    } catch (error) {
        console.log("Error: " + error.message);
        result.textContent = "Could not load dashboard: " + error.message;
    }
}

/*
  Timing result (from the console):
    Promise.all: ___ ms
    Sequential:  ___ ms

  Promise.all is faster because all three requests run at the same time,
  so it takes about as long as the slowest one. Sequential awaits wait for
  each request to finish before starting the next one, so the times add up.
*/