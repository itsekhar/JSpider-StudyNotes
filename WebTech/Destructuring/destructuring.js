// ArrrayDestucture

// let arr=["baby","babu","sona"]
// // let [friend,wife, crush]=arr
// let[,,crush]=arr
// // console.log(friend)
// // console.log(wife)
// console.log(crush)

// ObjectDestucture

// let obj={
//     username:"itSekhar",
//     age:25,
//     gender:"Male"
// }

// let{gender,username}=obj
// console.log(gender)
// // console.log(age)
// console.log(username)


// assignment


let arr = [
  { data: ["MetaData", { username: "itSekhar", address: { city: "BLR", pin: 617005 } }] },
];

// console.log(arr[0].data[1].address.pin)

let [{data:[,{username,address:{city,pin}}]}]=arr
console.log(pin)
console.log(username)
// console.log(address)