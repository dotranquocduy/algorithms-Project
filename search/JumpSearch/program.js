function JumpSearch(a, key){
    const n =  a.length;
    let i =0;
    let m = parseInt(Math.sqrt(n));
    let k = m;

    while(m < n && a[m] <= key){
        i = m;
        m  +=k;
        if (m > n -1){
            m = m -k;
            break;
        }

    }

    for(let j =i ; j <= m; j++){
        if(a[j] == key ){
            return j;
        }
    }
    return -1;
}

function main(){
    console.log("Welcome to Jump Search !!!");
    const readline = require("readline");
    const res = readline.createInterface({
        input : process.stdin,
        output: process.stdout
    });

    res.question("Enter your key : ", function(input){
        const key = parseInt(input);
        const a = [12, 44, 32, 18, 4, 10, 66 ,1 ,9, 72];
        a.sort((a,b) => a - b); // sort tang dan
        let index = JumpSearch(a, key);
        if(index >=0){
            console.log("The element of index in the array : " + index);
        }else{
            console.log("Not found element of index in the array !!");
        }
        res.close();
    })
}
main();