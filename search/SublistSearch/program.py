class Node:
    def __init__(self, value =0):
        self.next = None
        self.value = value

def main():
    #listmain: [2,5,3,3,6,7,0]
    #sublist: [3,6,7]
        root = Node(2)
        root.next =  Node(5)
        root.next.next = Node(3)
        root.next.next.next = Node(3)
        root.next.next.next.next = Node(6)
        root.next.next.next.next.next = Node(7)
        root.next.next.next.next.next.next = Node(0)
        subNode = Node(3)
        subNode.next = Node(6)
        subNode.next.next = Node(7)
        isPresent = SublistSearch(root, subNode)
        if isPresent:
            print("The sublist present in the list: ", isPresent)
        else:
            print("Unsuccessful data, sublist is not presented in listmain ", isPresent)
        

def SublistSearch(listmain, sublist):
    if(listmain == None and sublist == None):
        return True
    elif sublist == None or (sublist != None and listmain == None):
        return False
    
    ptr1 = listmain
    ptr2 = sublist

    while(listmain != None):
        ptr1 = listmain
        while(ptr2 != None):
            if ptr1 == None:
                return False
            elif ptr1.value == ptr2.value:
                ptr1 = ptr1.next
                ptr2 = ptr2.next
            else:
                break
        if ptr2 == None:
            return True
        listmain = listmain.next
        ptr2 = sublist
    
    return False

if __name__ =="__main__":
    main()