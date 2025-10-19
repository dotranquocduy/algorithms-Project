function main(){
     let arr = [6, 11, 19, 24, 33, 54, 67, 81, 94, 99];
	  console.log("Array elements are: \n");
      let str =""
      for(let array of arr){
        str += array + " ";
      
      }
    console.log(str);
    const readline = require("readline");
    const rq = readline.createInterface({
        input : process.stdin,
        output: process.stdout
    });
    rq.question("Enter your key: ", function(key){
        let index = exponetation(arr, key);
        if(index >=0){
            console.log("\nThe element to be searched: " + index);
        }else{
            console.log("\nUnsuccessful Search");
        }
        rq.close();
    })
}
function exponetation(a, key){
    let n = a.length;
    let high = n-1;
    let low =0;
    let i =0;
    let m = Number(Math.pow(2, i));
    if(a[0] == key){
        return 0;
    }
    while(a[m] <=key && m < n){
        i++;
        m = Number(Math.pow(2, i));
        while(low <= high){
            let mid = Number(Math.floor((low + high) /2));
            if(a[mid] == key){
                return mid;
            }else if(a[mid] < key){
                low = mid +1;
            }else if( a[mid] > key){
                high = mid -1;
            }
        }
    }
    return -1;
}

main();