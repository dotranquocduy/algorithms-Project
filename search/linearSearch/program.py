def main():
    print("hello")
    a = [12, 44, 32, 18, 4, 10, 66]
    n = 6
    print("\nLinear search :")
    key = int(input("\nEnter your key: "))
    linearSearch(a, n, key)

def linearSearch(a, n, key):
    flag = False
    for i in range(0, n):
        if a[i] == key:
            print("\nThe position of element in the array is ",i)
            flag = True
            break
    if (flag == False):
        print("\n not found position in the array")

if __name__ == "__main__":
    main()
