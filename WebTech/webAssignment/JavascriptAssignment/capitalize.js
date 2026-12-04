function capitalize(str) {
    let words = str.split(" ");
    let result = "";
    for (let i = 0; i < words.length; i++) {
        result += words[i].charAt(0).toUpperCase() + words[i].slice(1) + " ";
    }
    console.log(result.trim());
}
capitalize("salaam rockey bhai...");