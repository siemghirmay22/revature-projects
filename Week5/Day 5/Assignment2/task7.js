// Task 7: Fetch with Error Handling

function getPost(id) {
    let result = document.getElementById("result");
    result.textContent = "Loading...";

    fetch("https://jsonplaceholder.typicode.com/posts/" + id)
        .then(function (response) {
            if (!response.ok) {
                throw new Error(response.status);
            }
            return response.json();
        })
        .then(function (post) {
            result.textContent = "";

            let title = document.createElement("h3");
            title.textContent = post.title;

            let body = document.createElement("p");
            body.textContent = post.body;

            result.appendChild(title);
            result.appendChild(body);
        })
        .catch(function (error) {
            console.log("Error: " + error.message);
            if (error.message === "404") {
                result.textContent = "Post not found (404)";
            } else {
                result.textContent = "Error: " + error.message;
            }
        });
}

/*
  Tested: ID 1 and 50 show the post, ID 999 shows "Post not found (404)".

  fetch() does not reject on a 404 because the server still sent back a
  response. fetch() only rejects when there is no response at all, like a
  network error. For a 404, response.ok is false, so we check it ourselves
  and throw an error.
*/