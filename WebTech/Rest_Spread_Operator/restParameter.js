// function add(a,b){
//     console.log(a+b)
// }
// add(10,20)

function add(...a) {
  console.log(a.reduce((acc, ele) => acc + ele));
}
add(10, 20, 30, 40);

// function add(a,...b){
//     console.log(a.reduce((acc,ele)=>acc+ele))
// }
// add(10,20,30,40)
