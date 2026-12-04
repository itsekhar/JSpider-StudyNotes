// var
// D = Decleration
// I = Initialization
// RD = ReDecleration
// RI = ReInitialization
var x;// D
x = 30;// I
var y = 40;// D & I
var x;// RD
x=40;// RI
var x = 50;// RD & RI

let x1;// D
x1=1;// I
let y1=30;// D & I
// let x1;// RD
y1="abc";// RI
// let y1 = true;// RD & RI

// const x2;// D
x2=1;// I
const x2=10;
const y2=30;// D & I
// const x2;// RD
y2="abc";// RI
// const y2 = true;// RD & RI