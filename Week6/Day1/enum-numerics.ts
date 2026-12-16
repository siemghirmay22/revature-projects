enum Roles{
    Admin,
    Manager, 
    QA,
    Developer,
    User,

};

//console.log(Roles.Admin); // Output: 0
//console.log(Roles.Manager); // Output: 1
//console.log(Roles.Developer); // Output: 3

enum HTTPStatusCode{
    OK = 200,
    NotFound = 404,
    Server = 500,
};

//console.log(HTTPStatusCode.OK); // Output: 0
//console.log(HTTPStatusCode.NotFound); // Output: 1
//console.log(HTTPStatusCode.Server); // Output: 1

//console.log(Roles)

let myRole : Roles =  Roles.Developer;

function CanDeploy(role: Roles) {
    return role <= Roles.Manager;

};
