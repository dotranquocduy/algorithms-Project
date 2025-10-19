def main():
    print("Welcome to Interpolation search !! /n")
    key = int(input("Enter your key :"))
    a = [ 10, 14, 19, 26, 27, 31, 33, 35, 42, 44 ]
    low =0
    high = len(a) -1
    index = InterpolationSearch(a, low, high, key)
    if index != -1:
        print("The element is found at index", index) 
    else:
        print("Not found index in the array !")

def InterpolationSearch(a, low, high, key):
    while(low <= high):
        mid = low + (((high -low)*(key - a[low]))//(a[high] - a[low]))
        if a[mid] == key:
            return mid
        if key < a[mid]:
            return InterpolationSearch(a, low, mid -1, key)
        if key > a[mid]:
            return InterpolationSearch(a, mid+1, high, key)
    return -1


if __name__ == "__main__":
    main()