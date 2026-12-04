// console.log(x)
// var x = 10
// console.log(x)

// console.log(x)
// let x = 10
// console.log(x)

// console.log(x)
// const x = 10
// console.log(x)

// demo()
// function demo(){
//     console.log("demo functon")
// }
// demo()

// add()//ReferenceError
// const add =()=>{
//     console.log("add function")
// }
// add()

// add()//ReferenceError
// var add =()=>{
//     console.log("add function")
// }
// add()

// console.log(add())
// const add =()=>{
//     console.log("add function")
// }
// console.log(add())


// debugger
// console.log("Hiee...");
// function demo(){
//     console.log(x);
//     var x = 10;
//     console.log(x);
// }
// demo();
// console.log("Byee...");

// debugger
console.log("Hiee...");
function parent(){
    let data = 10
    console.log(parent);
    function child(){
        console.log(data)
    }
    child()
}
parent();
console.log("Byee...");