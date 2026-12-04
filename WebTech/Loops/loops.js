// loop
// 1. for loop
// 2. while loop
// 3. do-while loop
// 4. for-of loop
// 5. for-in loop

// 1. for loop

// syntax

// for(D&IDBCursor; CSSConditionRule; updation){
//     code
// }
// ex:

// for(var i=1;i<=5;i++){
//     console.log(i)
// }

// var Ex = [
//   "Nandini",
//   "Keerthi",
//   "Alaka",
//   "Sanjana",
//   "Baisakhi",
//   "Aishwarya",
//   "Somali",
//   "Truptee",
//   "Bidusmita",
//   "Megha",
// ];

// for (var i=0;i<Ex.length;i++){
//     console.log(Ex[i])
// }

// 2. while loop
// Syntax
// D&I
// while(condition){
//     code
//     updation
// }

// Note: while loop not gonna execute without condition when for loop goes to infinite loop...

// var Ex = [
//   "Nandini",
//   "Keerthi",
//   "Alaka",
//   "Sanjana",
//   "Baisakhi",
//   "Aishwarya",
//   "Somali",
//   "Truptee",
//   "Bidusmita",
//   "Megha",
// ];
// var i = 0;
// while (i < Ex.length) {
//   console.log(Ex[i]);
//   i++;
// }

// 3. do-while loop
// do{
//     codeeeee
//     updationnnnn
// }while(condition)

// var i = 1;
// do {
//   console.log(i);
//   i++;
// } while (i <= 5);

// 4. for-of loop (data types with index value)

// var Ex = [
//   "Nandini",
//   "Keerthi",
//   "Alaka",
//   "Sanjana",
//   "Baisakhi",
//   "Aishwarya",
//   "Somali",
//   "Truptee",
//   "Bidusmita",
//   "Megha",
// ];

// for(var names of Ex){
//     console.log(names)
// }

// var str="ChandraSekhar";
// for(var ch of str){
//     console.log(ch)
// }

// 5. for-in loop (it will fetch keys for object and Index values for Arrays and Strings)
//if dup keys is preseent inside a obj then last key will print...
// var obj = {
//     Name:"Sekhar",
//     Age:25,
//     Gender:"male",
//     Job:undefined,
//     Married:false,
//     Kids:null,
//     Friends:["friend1", "friend2", "friend3"],
//     Address:{
//         City:"Bengaluru",
//         PinCode:"123456"
//     }
// }

// for(var key in obj){
//     console.log(obj.key)// dot notaion(it will check direct key present in object)
//     console.log(obj[key])// Array notation(it will check for the key value during the runtime)
// }

// break

// var Ex = [
//   "Nandini",
//   "Keerthi",
//   "Alaka",
//   "Sanjana",
//   "Baisakhi",
//   "Aishwarya",
//   "Somali",
//   "Truptee",
//   "Bidusmita",
//   "Megha",
// ];

// for (var i=0;i<Ex.length;i++){
//     if(i===5){
//         // break;// after the condition it won't iterate further
//         // continue;// after the condition it Skips the perticular iteration rest are printed as well

//     }

//     console.log(Ex[i])
// }

// wajsp to find the length without using length method
var str = "Channdra Sekhar";
var count = 0;
var i = 0;
while (str[i] != undefined) {
  count++;
  i++;
}
console.log("length of the String :" + count);
