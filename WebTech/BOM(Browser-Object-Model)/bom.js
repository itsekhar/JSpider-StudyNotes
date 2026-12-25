const db = {
  user: "Iron Man",
  email: "itsekhar.dev@gmail.com",
  password: "1234",
};

function login() {
  const email = prompt("Enter your email");
  const password = prompt("Enter your password");

  if (email === db.email && password === db.password) {
    location.href = "./Home.html";
  } else location.href = "./Login.html";
}

function logout() {
  const res = window.confirm("Are you sure to logout");
  if (res) {
    location.href = "./Login.html";
  } else {
    location.href = "./Home.html";
  }
}

// setTimeout
// if(location="./Home.html"){
//     setTimeout(() => {
//       alert("I'm " + db.user);
//     }, 2000);

//     setInterval(() => {
//       alert("I Love You 3000");
//     }, 3000);
// }

// const d1=new Date()
// console.log(d1.getDate())
// console.log(d1.getDay())
// console.log(d1.getFullYear())
// console.log(d1.getHours())
// console.log(d1.getMonth())
// console.log(d1.getTime())




