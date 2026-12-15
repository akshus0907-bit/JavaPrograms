//single LinkedList
 class Node{
	 int data;
	 Node next;
	 
	 Node(int data){
		 this.data=data;
		 this.next=null;
	 }
 }
 public class SingleLinkedList{
	 Node head=null;
	 void insert(int data){
		 Node newNode=new Node(data);
		 newNode.next=head;
		 head=newNode;
		
		 
	 }
	 //delete at beginning
	 void delete(){
		if(head==null){
			System.out.println("linked list is empty");
		}
		else{
			head=head.next;
		}
	 }
	 //delete at end
	 void deleteEnd(){
		 if(head==null){
			 System.out.println("linked list is empty");
		 }
		 else if(head.next==null){
			 head=null;
		 }
		 else{
			 Node temp=head;
			 while(temp.next.next!=null){
				 temp=temp.next;
			 }
			 temp.next=null;
		 }
	 }
	 void deletePosition(int position){
		 if(head==null||position<1){
			 System.out.print("Invalid position or Empty list");
		 }
		 else if(position==1){
			 head=head.next;
			 
		 }
		 else{
			 Node temp=head;
			 for(int i=1;i<position-1 && temp!=null;i++){
				 temp=temp.next;
			 }
		 if(temp==null||temp.next==null){
			 System.out.print("Invalid position");
		 }
		 else{
			 temp.next=temp.next.next;
		 }
		 }
	 }
	 void display(){
		 Node temp=head;
		 while(temp!=null){
			 System.out.print(temp.data+"->");
			 temp=temp.next;
		 }
		 System.out.println("null");
	 }
 
 public static void main(String[]args){
	 SingleLinkedList list=new SingleLinkedList();
	 list.insert(10);
	 list.insert(20);
	 list.insert(30);
	 list.insert(40);
	 list.insert(50);
	 System.out.println("display before delete");
	 list.display();
	 
	 list.delete();
	 System.out.println("diaply after delete");
	 list.display();
	 
	 list.deleteEnd();
	 System.out.println("displa after delete at end");
	 list.display();
	 
	 list.deletePosition(2);
	 System.out.println("display after middle");
	 list.display();
 }
 }