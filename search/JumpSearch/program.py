import math;
def main():
    print("welcome to Jump Search !!")
    a = [12, 44, 32, 18, 4, 10, 66 ,1 ,9, 72]
    a.sort(key=None,reverse=False)
    key = int(input("Enter your key : "))
    index = JumpSearch(a, key)
    if(index !=-1):
        print("The position of element in the array is ", index)
    else:
        print("Not found position of element in the array !!")


def JumpSearch(a, key):
    i =0
    n = len(a)
    m = int(math.sqrt(n))
    k = m

    while(m < n and a[m] <= key):
        i = m
        m +=k
        if(m > n-1):
            m = m -k
            break
    
    for j in range(i, m +1):
        if a[j] == key:
            return j
    
    return -1

if __name__ == "__main__":
    main()