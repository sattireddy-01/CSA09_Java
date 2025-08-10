package Training;
class Node{
	int data;
	Node next;
	Node(int data){//constructor creaTED
	this.data=data;
}
}
class linkedlist{
	Node head,tail;
	public void insert(int data) {
		Node n=new Node(data);
		n.next=null;
		if(head==null) {
			head=n;
			tail=n;
		}
		else {
			tail.next=n;
			tail=n;
		}
	}
	public void display() {
		Node temp=head;
		
		while(temp!=null) {
			System.out.println(temp.data);
			temp=temp.next;
		}
	}
}


public class LinkedListExample {

	public static void main(String[] args) {
		// TODO Auto-generated method st
		linkedlist l1=new linkedlist();
		l1.insert(10);
		l1.insert(20);
		l1.insert(30);
		l1.display();
		
	}

}
