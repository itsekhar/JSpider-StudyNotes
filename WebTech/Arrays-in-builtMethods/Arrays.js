// let arr = [1,2,3,4,5,6]
// // console.log(arr)
// // console.log(arr.length)

// // arr.push(7,8,9,10)
// console.log(arr)

// // arr.pop()
// // arr.pop()
// // arr.pop()
// // arr.pop()
// // arr.pop()
// // console.log(arr)

// arr.unshift(-4,-3,-2,-1,0)
// // console.log(arr)

// arr.shift()
// arr.shift()
// arr.shift()
// arr.shift()
// arr.shift()
// console.log(arr)

// let arr= ["a","b","c","d","e"]
// console.log(arr)
// // console.log(arr.slice(1,4))
// // console.log(arr)

// arr.splice(3,0,"new","new1")
// console.log(arr)

// ! Loop

// let arr = [1,2,3,4,5]
// // arr.map((ele,index,a)=>{
// //     console.log(ele+"index"+index)
// //     console.log(a)
// //     console.log("__________")
// // })

// // arr.forEach((ele,index,a)=>{
// //     console.log(ele+"index"+index)
// //     console.log(a)
// //     console.log("__________")
// // })

// const res = arr.map((ele)=>ele*2)
// console.log(arr)
// console.log(res)

// const res2 = arr.forEach((ele)=>ele*2)
// console.log(arr)
// console.log(res2)

// let arr=[1,2,3,4,5,6,7,8,9]
// let res=arr.filter((ele)=>ele%2===0 && ele>5)
// console.log(res)
// let res1=arr.filter((ele)=>ele>10)
// console.log(res1)

// console.log(arr)

let arr = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10];

// let sum = arr.reduce((acc, ele) => acc + ele);
// console.log(sum);

// let res = arr.reduceRight((acc, ele) => acc + ele);
// console.log(res);

let res=arr.some((ele)=>ele>100)
console.log(res);

let result=arr.every((ele)=>ele<10)
console.log(result);