function calculator(a,b,c){
    if(c==='+')
        console.log(a+b)
    else if(c==='-')
        console.log(a-b)
    else if(c==='*')
        console.log(a*b)
    else if(c==='/')
        console.log(a/b)
    else
        console.log("invalid operator")
}
calculator(10,20,'%')