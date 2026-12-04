// let str = "madam";
// let res = "";
// for(let i=str.length-1;i>=0;i--){
//     res+=str[i];
// }
// if(str===res)
//     console.log(str +" is palindrome")
// else
//     console.log(str +" is not palindrome")
function palindrome(str) {
  return str === str.split("").reverse().join("");
}
console.log(palindrome("madam"));
