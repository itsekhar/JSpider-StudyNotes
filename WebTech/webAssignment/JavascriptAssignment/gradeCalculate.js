var mark = [40, 40, 40, 40, 40, 40], percentage = 0, sum = 0, flag=true;
for (var i = 0; i < mark.length; i++) {
  if (mark[i] < 35)
    flag=false;
else
    sum += mark[i];
}
if(flag === true){
    percentage = (sum / 600) * 100;
    if(percentage>=90)
        console.log("Grade : A+");
    else if(percentage>=80)
        console.log("Grade : A");
    else if(percentage>=70)
        console.log("Grade : B+");
    else if(percentage>=60)
        console.log("Grade : B");
    else if(percentage>=50)
        console.log("Grade : C");
    else 
        console.log("Grade : D");    
}
else 
    console.log("better luck next Sem...");