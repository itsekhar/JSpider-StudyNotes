// function add(a,b){
//     console.log(a+b)
//     // console.log(arguments);//[Arguments] { '0': 50, '1': 40, '2': 50 }
// }
// add(50,40);//90, [Arguments] { '0': 50, '1': 40 }
// add(50,40,50);//90, [Arguments] { '0': 50, '1': 40, '2': 50 }
// add(50);//NaN, [Arguments] { '0': 50 }
// add(50,"%");

// Example

// function calculator(a,b,c){
//     if(c==='+')
//         console.log(a+b)
//     else if(c==='-')
//         console.log(a-b)
//     else if(c==='*')
//         console.log(a*b)
//     else if(c==='/')
//         console.log(a/b)
//     else
//         console.log("invalid operator")
// }
// calculator(10,20,'%')

// 1. Named function

// 2. Anounymous function

// 3. function Expression

// 4. Arrow function

// var add=(a,b)=>{
//     console.log(a+b);
// }
// add(10,20)

// explicit return

// var add=(a,b)=>{
//     return a+b;
// }
// var res=add(20,30)
// console.log(res)

// implicit return

// var sub=(a,b)=>a-b;
// var result=sub(10,5);
// console.log(result);

// greet

// var greet=name=>"Good Morning"+name;
// console.log(greet(" Sekhar"));

// ! function with return keyword

// task by using function, con

// function printnums(nums){
//     for(var i=1; i<=nums; i++){
//         if(i%2===0){
//             // console.log(i)
//             continue;
//             // break;
//             // return;
//         }
//         else
//             console.log(i)
//     }
//     console.log("Hieee...");
//     console.log("Hieee...");
//     console.log("Hieee...");
//     console.log("Hieee...");
//     console.log("Hieee...");
// }

// printnums(10)

// 5. 
// 6. 
// 7. js curring

// function parent(){

// }

// 8. generator function

function* playPause(){
    yield "pause";
    yield "play";
}
var spotify = playPause();
console.log(spotify.next().value);
console.log("pause the music");
console.log(spotify.next().value);
console.log("play the music");
console.log(spotify.next().value);