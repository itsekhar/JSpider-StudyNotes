// let str = "hello world";
// let res = "";
// for(let i=str.length-1;i>=0;i--){
//     res+=str[i];
// }
// console.log(res)


// !PrimeNum
function isPrime(n) {
  for (let i = Math.floor(n / 2); i >= 2; i--) {
    if (n % i === 0) return false
  }
  return true
}

console.log(isPrime(29))