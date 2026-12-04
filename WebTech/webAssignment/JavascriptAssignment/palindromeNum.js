function palindrome(num) {
  return num.toString() === String(num).split(" ").reverse().join(" ");
}
console.log(palindrome(12321));
