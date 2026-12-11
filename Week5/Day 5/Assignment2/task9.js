// Task 9: Task 7 rewritten with async / await

async function getPostAsync(id) {
    let result = document.getElementById("result");
    let loading = document.getElementById("loading");
    result.textContent = "";
    loading.style.display = "block";

    try {
        let response = await fetch("https://jsonplaceholder.typicode.com/posts/" + id);
        if (!response.ok) {
            throw new Error(response.status);
        }
        let post = await response.json();

        let title = document.createElement("h3");
        title.textContent = post.title;

        let body = document.createElement("p");
        body.textContent = post.body;

        result.appendChild(title);
        result.appendChild(body);
    } catch (error) {
        console.log("Error: " + error.message);
        if (error.message === "404") {
            result.textContent = "Post not found (404)";
        } else {
            result.textContent = "Error: " + error.message;
        }
    } finally {
        // hide Loading... whether it worked or not
        loading.style.display = "none";
    }
}

// Load posts 1, 2 and 3 one after another
async function loadThreePosts() {
    let result = document.getElementById("result");
    result.textContent = "";
    let ids = [1, 2, 3];

    try {
        for (let id of ids) {
            let response = await fetch("https://jsonplaceholder.typicode.com/posts/" + id);
            if (!response.ok) {
                throw new Error(response.status);
            }
            let post = await response.json();
            console.log("Post " + id + ": " + post.title);

            let title = document.createElement("p");
            title.textContent = "Post " + id + ": " + post.title;
            result.appendChild(title);
        }
    } catch (error) {
        console.log("Error: " + error.message);
        result.textContent = "Error: " + error.message;
    }
}