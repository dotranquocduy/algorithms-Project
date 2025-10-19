function main(){

      let key;
        let arr = [ 6, 11, 19, 24, 33, 54, 67, 81, 94, 99 ];
        console.log("Array elements are: ");
        let str ="";
        for (let j = 0; j < arr.length; j++) {
           str +=arr[j] + " ";
        } 
         console.log(str);
        key = 67;
        console.log("\nThe element to be searched: " + key);
        let pos = FibonacciSearch(arr, key);
        if (pos >= 0)
            console.log("\nThe element is found at index " + pos);
        else
            console.log("\nUnsuccessful Search");
}

function FibonacciSearch(a, key){
    let n = a.length;
    let fibm2 = 0;
    let fibm1 = 1;
    let fibm = fibm1 + fibm2;
    let offset = -1;

    while(fibm < n){
        fibm2 = fibm1;
        fibm1 = fibm;
        fibm = fibm1 + fibm2;
    }
    while (fibm > 1){
        let i = Math.min(offset + fibm2, n -1);
        if(a[i] == key){
            return i;
        }
        else if(a[i] < key){
            fibm = fibm1;
            fibm1 = fibm2;
            fibm2= fibm -fibm1;
            offset =i;
        }
        else if( a[i] > key){
            fibm = fibm2;
            fibm1 = fibm1 -fibm2;
            fibm2 = fibm -fibm1;
        }
    }
    return -1;
}



main();