  function main(){
    const readline = require('readline');
    const res = readline.createInterface({
        input : process.stdin,
        output: process.stdout
    });

    let a = [12, 44, 32, 18, 4, 10, 66];
    let n =6;

    console.log("Linear Search ....")
    res.question("Enter your key: ",function(input){
        const key = parseInt(input);
        linearSearch(a, n, key);
        res.close();
    });
    
}
function linearSearch(a, n, key){
    let flag = false;
    for(let i =0; i <= n; i++ ){
        if(a[i] == key){
            console.log("The position of the element in the array ", i);
            flag = true;
        }
    }
    if(!flag){
        console.log("Not found the position of the element in the array");
    }
}

main()