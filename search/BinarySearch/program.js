  function main(){
    console.log("welcome to Binary search !!!");
    const readline = require("readline");
    const res = readline.createInterface({
        input: process.stdin,
        output: process.stdout
    });
    res.question("Enter your key: ", async function(input){
         let a = [6, 12, 14, 18, 22, 39, 55, 182];
         let low =0;
         let high = a.length -1;
         const key = parseInt(input);
         BinarySearch(a, low, high, key);
         res.close();
    });
}
function BinarySearch(a, low, high, key){
    let mid = Math.floor((low + high) /2);

    if(low <= high){
        if(a[mid] == key){
            console.log("Element found at index: ", mid);
        }
        else if(key < a[mid]){
            BinarySearch(a, low, mid -1, key);
        }
        else if(key > a[mid]){
            BinarySearch(a, mid + 1, high, key);
        }
    }else{
        console.log("Unsuccessful Binary search !!");
    }
}

main();