import math
def ExponetationSearch(a, key):
    i = 0
    low = 0
    n = len(a)
    high = n-1
    m = int(math.pow(2, i))

    if a[0] == key:
        return 0

    while(a[m] <= key and m < n):
        m = int(math.pow(2,i))
        i +=1
        while(low <= high):
            mid = int((low + high) //2)
            if(a[mid] == key):
                return mid
            elif (a[mid] < key):
                low = mid + 1
            elif (a[mid] > key):
                high = mid -1
        
    return -1

def main():
    arr = [6, 11, 19, 24, 33, 54, 67, 81, 94, 99];
    print("\n Array elements are: ")
    for i in range(0, len(arr) -1):
        print(arr[i], end=" ")
    print("\n===================================")
    key = int(input("Enter your key: "))
    index = ExponetationSearch(arr, key)
    if index >=0:
        print("\nThe element to be searched: " , index)
    else:
        print("\nUnsuccessful Search")

if __name__ == "__main__":
    main()