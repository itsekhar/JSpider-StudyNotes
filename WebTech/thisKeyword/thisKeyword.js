// const obj={
//     username:"itSekhar",
//     age:25,
//     greet(){
//         console.log(this)
//     },
//     speak:function(){
//         console.log(this.username)
//     },
//     eat:()=>{
//         console.log(this.username)
//     }
// }

// obj.greet()
// obj.speak()
// obj.eat()

// "use strict"

function demo(){
    console.log(this)
}

const demo1=()=>{
    console.log(this)
}