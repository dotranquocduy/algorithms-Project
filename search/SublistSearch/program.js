class Node{
    constructor(data){
        this.data = data;
        this.next = null;

    }
}


function subListSearch(listmain, sublist) {
    let ptr1 = listmain; // doc tung node cua listmain
    let ptr2 = sublist; // doc tung node cua sublist
    if(listmain == null && sublist == null){
        return true;
    }
    if(sublist == null || (sublist != null && listmain == null)){
        return false;
    }

    while (listmain != null) {
        let ptr1 = listmain;

        while (ptr2 != null) {
            if(ptr1 == null){
                return false;
            }else if(ptr1.data == ptr2.data){
                ptr1 = ptr1.next;
                ptr2 = ptr2.next;
            }else
                break;
        }

        if(ptr2 == null){
            return true;
        }
        
        listmain = listmain.next;
        ptr2 = sublist;
    }
    return false;

 }

function main(){
    // listmain: [2,5,3,3,6,7,0]
    // sublist: [3,6,7]
        let root = new Node(2);
        root.next = new Node(5);
        root.next.next =new Node(3);
        root.next.next.next =new Node(3);
        root.next.next.next.next =new Node(6);
        root.next.next.next.next.next =new Node(7);
        root.next.next.next.next.next.next =new Node(0);
        let subNode =new Node(3);
        subNode.next =new Node(6);
        subNode.next.next =new Node(7);
        let isPresent = subListSearch(root, subNode);
        if (isPresent) {
            console.log("The sublist present in the list: " + isPresent);
        } else {
            console.log("Unsuccessful data, sublist is not presented in listmain " + isPresent);
        }
}
main();
