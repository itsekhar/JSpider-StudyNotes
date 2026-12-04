// str="aabbccd"
// res=""
// for(let i=0;i<str.length;i++){
//     if(!res.includes(str[i]))
//         res+=str[i]
// }
// console.log(res)
function toUppercase(str) {
  let res = "";
  for (let i = 0; i < str.length; i++) {
    var ch = str.charCodeAt(i);
    if (ch >= 97 && ch <= 122) {
      res += String.fromCharCode(ch - 32);
    } else res += str[i];
  }
  console.log(res);
}
// toUppercase("chandraSekhar");

function toLowerCase(str) {
  let res = "";
  for (let i = 0; i < str.length; i++) {
    var ch = str.charCodeAt(i);
    if (ch >= 65 && ch <= 90) {
      res += String.fromCharCode(ch + 32);
    } else res += str[i];
  }
  console.log(res);
}
// toLowerCase("cHANDRAsEKHAR");