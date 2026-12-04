function freq(str) {
    for (let i = 0; i < str.length; i++) {
        if (str[i] == char) {
            continue
        }
        let count = 1
        var char = str[i];
        for (let j = i + 1; j < str.length; j++) {
            if (str[i] == str[j]) {
                count++
            }
        }
        console.log((str[i] + " = " + count))
    }
}
