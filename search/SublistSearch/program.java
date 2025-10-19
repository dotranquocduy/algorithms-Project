package search.SublistSearch;

import java.util.Scanner;

public class program {
    public static void main(String[] args) {
        // listmain: [2,5,3,3,6,7,0]
        // sublist: [3,6,7]


        // InsertPrint();
        printShow();

    }
    static void InsertPrint(){
        Node root = newNode(2);
        root.next = newNode(5);
        root.next.next = newNode(3);
        root.next.next.next = newNode(3);
        root.next.next.next.next = newNode(6);
        root.next.next.next.next.next = newNode(7);
        root.next.next.next.next.next.next = newNode(0);
        Node subNode = newNode(3);
        subNode.next = newNode(6);
        subNode.next.next = newNode(7);
        boolean isPresent = SublistSearch(root, subNode);
        if (isPresent) {
            System.out.print("The sublist present in the list: " + isPresent);
        } else {
            System.out.print("Unsuccessful data, sublist is not presented in listmain " + isPresent);
        }
    }

    static void printShow() {
        System.out.println("=================================================");
        System.out.println("Please enter number of element in list main:  ");
        try (Scanner scanner = new Scanner(System.in)) {
            int index1 = scanner.nextInt();

            // nhap node dau tien
            System.out.print("Enter the value of element 1: ");
            int headIndex1 = scanner.nextInt();
            Node head1 = newNode(headIndex1);
            Node currentNode1 = head1; // node ao tam thoi

            for (int i = 1; i < index1; i++) {
                System.out.print("Enter the value of element " + (i + 1) + ": ");
                int value = scanner.nextInt();
                currentNode1.next = newNode(value);
                currentNode1 = currentNode1.next;
            }
            System.out.println("-----------------------------------------------------");
            System.out.println("Please enter number of element in Sublist:  ");
            int index2 = scanner.nextInt();

            // nhap node dau tien
            System.out.print("Enter the value of element 1: ");
            int headIndex2 = scanner.nextInt();
            Node head2 = newNode(headIndex2);
            Node currentNode2 = head2; // node ao tam thoi

            for (int i = 1; i < index2; i++) {
                System.out.print("Enter the value of element " + (i + 1 ) + ": ");
                int value = scanner.nextInt();
                currentNode2.next = newNode(value);
                currentNode2 = currentNode2.next;
            }

            boolean isPresent = SublistSearch(head1, head2);
            if (isPresent) {
                System.out.print("The sublist present in the list " + isPresent);
            } else {
                System.out.print("Unsuccessful data, sublist is not presented in listmain " + isPresent);
            }
        }

    }

    static class Node {
        Node next;
        int data;
    }

    static Node newNode(int key) {
        Node node = new Node();
        node.data = key;
        node.next = null;
        return node;
    }

    public static boolean SublistSearch(Node listMain, Node subList) {
        Node ptr1 = listMain; // tung thanh phan cua node 1
        Node ptr2 = subList;
        if (listMain == null && subList == null) {
            return true;
        }
        if (subList == null || (subList != null && listMain == null)) {
            return false;
        }
        while (listMain != null) {
            ptr1 = listMain;

            while (ptr2 != null) {
                if (ptr1 == null) {
                    return false;
                } else if (ptr1.data == ptr2.data) {
                    ptr1 = ptr1.next;
                    ptr2 = ptr2.next;
                } else {
                    break;
                }
            }
            if (ptr2 == null) {
                return true;
            }

            listMain = listMain.next;
            ptr2 = subList;
        }
        return false;
    }
}
