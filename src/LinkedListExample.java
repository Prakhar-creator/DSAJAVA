public class LinkedListExample {

    class node{
        int data;
        node next;
        node(int data)
        {
            this.data=data;
            this.next=null;
        }
    }
    node head=null;
    node tail=null;
    void addNode(int data)
    {
        node newnode = new node (data);

        if(head==null)
        {
            head=newnode;
            tail=newnode;
            return;
        } else{

            tail.next=newnode;
            tail=newnode;

        }
    }

    void traverseList()
    {
        node tmp=head;
        if(tmp==null)
        {
            return;
        }

        while(tmp!=null)
        {
           System.out.println("List node data= "+tmp.data);
           tmp= tmp.next;
        }
    }

    public static void main(String[] args) {
        LinkedListExample li =new LinkedListExample();
        li.addNode(1);
        li.addNode(2);
        li.traverseList();
    }
    }

