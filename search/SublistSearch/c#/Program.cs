public class Program
{
    class Node
    {
        public int? data;
        public Node? next;
    }
    static Node NewNode(int key)
    {
        Node node = new Node();
        node.data = key;
        node.next = null;
        return node;
    }
    public static void Main(String[] args)
    {
        Node root = NewNode(2);
        root.next = NewNode(5);
        root.next.next = NewNode(3);
        root.next.next.next = NewNode(3);
        root.next.next.next.next = NewNode(6);
        root.next.next.next.next.next = NewNode(7);
        root.next.next.next.next.next.next = NewNode(0);
        Node subNode = NewNode(3);
        subNode.next = NewNode(6);
        subNode.next.next = NewNode(7);
        Boolean isPresent = SublistSearch(root, subNode);
        if (isPresent)
        {
            Console.WriteLine("The sublist present in the list: " + isPresent);
        }
        else
        {
            Console.WriteLine("Unsuccessful data, sublist is not presented in listmain " + isPresent);
        }
    }
    static Boolean SublistSearch(Node? listMain, Node? subList)
    {
        Node? ptr1 = listMain;
        Node? ptr2 = subList;

        if (listMain == null && subList == null)
        {
            return true;
        }
        if (subList == null || (subList != null && listMain == null))
        {
            return false;
        }


        while (listMain != null)
        {
            ptr1 = listMain;
            while (ptr2 != null)
            {
                if (ptr1 == null)
                {
                    return false;
                }
                else if (ptr1.data == ptr2.data)
                {
                    ptr1 = ptr1.next;
                    ptr2 = ptr2.next;
                }
                else
                    break;
            }
            if (ptr2 == null)
            {
                return true;
            }

            listMain = listMain.next;
            ptr2 = subList;
        }
        return false;
    }
}