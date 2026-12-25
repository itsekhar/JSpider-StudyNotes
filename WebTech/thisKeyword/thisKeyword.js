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

// function demo(){
//     console.log(this)
// }

// const demo1=()=>{
//     console.log(this)
// }

// const company={
//     name:"ABC",
//     team:{
//         name:"Frontend",
//         show(){
//             console.log(this.name)
//         }
//     }
// };

// company.team.show();

// const user = {
//   name: "Ravi",
//   greet() {
//     console.log(this.name);
//   }
// };

// console.log(user)

const person={
    name:"Sekhar",
    friend:{
        name:"Chandu",
        show(){
            const display=()=>{
                console.log(this.name)
            }
            display()
        }
    }
}

person.friend.show()