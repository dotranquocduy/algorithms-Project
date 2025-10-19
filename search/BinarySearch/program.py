

def main():
    print("welcome to Binary Search !! ")
    a = [6, 12, 14, 18, 22, 39, 55, 182]
    key =int(input("Enter your key : "))
    low = 0
    high = len(a) -1
    BinarySearch(a, low, high, key)

def BinarySearch(a, low, high, key):
    mid = (low + high) // 2

    if low <= high:
        if a[mid] == key:
            print("Element found at index", mid)
        elif key < a[mid]:
            BinarySearch(a, low, mid -1, key)
        elif key > a[mid]:
            BinarySearch(a, mid +1, high, key)
    else:
        print("Unsuccessful Binary Search!!")


if __name__ =="__main__":
    main()