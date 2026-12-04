function password(str, number) {

    var fetchFirstChar = str.charAt(0)
    var upperFirstChar = fetchFirstChar.toUpperCase()
    var intialThreeChar = upperFirstChar + str.slice(1, 3)
    var numToString = number.toString()
    var lastFourNumber = numToString.slice(6)
    return intialThreeChar + '@' + lastFourNumber
}
console.log(password('itsekhar', 6370006969))