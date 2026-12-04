// var num=1;
// function nums(count){
//     if(count<=0)return;
//     console.log(num);
//     num++;
//     count--;
//     nums(count);
// }
// nums(10);

function num(count){
    if(count>100)return;
    console.log(count);
    count++;
    num(count);
}
num(1);