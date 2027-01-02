package LinkedList;

public class SinglyLinkedList {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public SinglyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }
   public void insertData(int data){
     Node newNode = new Node(data);
     if (head==null&& tail == null) {

        head = newNode;
        tail  =newNode;
     }
     else{
        newNode.next = head;
        head = newNode;
     }
     size++;
    //  System.out.println(newNode.data);
    //  System.out.println(tail.data);
   }
   public  void  insertAtTail(int data){
    Node neewNode = new Node(data);
    if (head==null&&tail==null) {
        head = neewNode;
        tail=neewNode;
    }
    else{
        tail.next = neewNode;
        tail = neewNode;
    }
    size++;
   }
   public  void insertByPosition(int position, int data){
    if (position<1||position>size+1) {
        return;
    }
    if (position==1) {
        insertData(data);
    }
    if (position==size+1) {
        insertAtTail(data);
    }
    Node prevNode = head;

    // Reach the node just before the required position
    for (int i = 1; i < position - 1; i++) {
        prevNode = prevNode.next;
    }
    Node newNode = new Node(data);
    newNode.next = prevNode.next;
    prevNode.next = newNode;
    size++;
   }
   //traversal 
   public void printList(int data){
    Node temp = head;

    while (temp!=null) {
    
     System.out.println(temp.data);
     temp =temp.next;
   }
   
   }
   public int positonOfTarget(int target){
    Node temp = head;
    int position = 1;
    while (temp!=null) {
        if (temp.data==target) {
            return position;
        }
        else{
            temp=temp.next;
            position++;
        }
    }
    return  -1;
   }
   //update at position
   public void updateAtPosition(int positon,int newValue){
    Node temp = head;
    if (positon<1||positon>size+1) {
        System.out.println("invailid Position");
        return ;
    }
      for (int i = 0; i <positon-1; i++) {
       temp = temp.next;
      }
      temp.data = newValue;
   }
   public void replaceOldValue(int old,int newData){
     Node temp = head;
     while (temp!=null) {
        if (temp.data==old) {
            temp.data=newData;
        }
        else{
            temp = temp.next;
        }
     }
   }
    public static void main(String[] args) {

         SinglyLinkedList list = new SinglyLinkedList();
         list.insertData(50);
         list.insertData(100);
         list.updateAtPosition(100, 0);
    }
}