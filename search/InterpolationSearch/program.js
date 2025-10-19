function main(){
    const a =[ 10, 14, 19, 26, 27, 31, 33, 35, 42, 44 ];
    let low = 0;
    let high = a.length -1;
    console.log("welcome to your Interpolation Search !");
    const readline = require("readline");
    const res = readline.createInterface({
        input: process.stdin,
        output: process.stdout
    })
    res.question("Enter your key: ", function(input){
        const key = parseInt(input);
        let index = InterpolationSearch(a, low, high, key);
        console.log("The element is found at index : " + index);
        res.close();
    })
}
function InterpolationSearch(a, low, high, key){
    while(low <= high){
        let mid = Math.floor(low + ((high - low)*(key - a[low])/(a[high] -a[low])));
        if(a[mid] == key){
            return mid;
        }else if(key < a[mid]){
            return InterpolationSearch(a, low, mid -1, key);
        }else if(key > a[mid]){
            return InterpolationSearch(a, mid + 1, high, key);
        }
    }
    return -1;
}
main();