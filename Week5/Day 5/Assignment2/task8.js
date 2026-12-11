// Task 8: Fetch POST - Create a Post

let newPost = {
    title: "My first post",
    body: "Sending a POST request with fetch",
    userId: 1
};

fetch("https://jsonplaceholder.typicode.com/posts", {
    method: "POST",
    headers: {
        "Content-Type": "application/json"
    },
    body: JSON.stringify(newPost)
})
    .then(function (response) {
        console.log("Status: " + response.status);
        if (!response.ok) {
            throw new Error("Request failed: " + response.status);
        }
        return response.json();
    })
    .then(function (data) {
        console.log(data);
        console.log("New post id: " + data.id);
    })
    .catch(function (error) {
        console.log("Error: " + error.message);
    });

/*
  Status is 201, which means "Created": the request worked and the server
  created a new post. The server gives it id 101. JSONPlaceholder is a fake
  API, so the post is not really saved.
*/