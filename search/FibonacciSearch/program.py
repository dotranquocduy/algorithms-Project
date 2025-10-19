import math
def FibonacciSearch(a, key):
    n = len(a)
    fibm2 =0
    fibm1 =1
    fibm = fibm1 + fibm2
    offset = -1
    while fibm < n:
        fibm2 = fibm1
        fibm1 = fibm
        fibm = fibm1 + fibm2
    

    while fibm > 1:
        i = min(offset + fibm2, n - 1)
        if a[i] == key:
            return i
        elif a[i] < key:
            # phuong phap fibonacci 1
            fibm = fibm1
            fibm1 = fibm2
            fibm2 = fibm -fibm1
            offset = i
        elif a[i] > key:
            # phuong phap fibonacci 2
            fibm = fibm2
            fibm1 = fibm1 - fibm2
            fibm2 = fibm - fibm1
    
    return -1



def main():
        arr = [ 6, 11, 19, 24, 33, 54, 67, 81, 94, 99 ]
        print("Array elements are: ")
        for j in range(0, len(arr)): 
            print(arr[j], end=" ")
        
        key = 67
        print("\nThe element to be searched: ", key)
        pos = FibonacciSearch(arr, key)
        if pos >= 0 :
            print("\nThe element is found at index ", pos)
        else :
            print("\nUnsuccessful Search")


if __name__ == "__main__":
    main()