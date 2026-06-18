package com.structure;

public class LinkedLists {
	
	private Node head;
	private Node tail;
	private int size;
	
	//to initialize empty Linked List (new Linked List)
	public LinkedLists()
	{
		this.size = 0;
	}
	private class Node {
		private int value;
		private Node next;
		
		public Node (int value) {
			this.value = value;
		}
		public Node (int value, Node next) {
			this.value = value;
			this.next = next;
		}
		
	}
	
	public void insertAtFirst(int val) {
		Node first = new Node(val);
		first.next = head;
		head = first;
		
		if(tail == null) {
			tail = head;
		}
		size += 1;
	}
	
	public void displayList() {
		Node temp = head;
		while(temp != null) {
			System.out.print(temp.value + "-> ");
			temp = temp.next;
		}
		System.out.println("END");
	}
	
	public void insertAtLast(int val) {
		if(tail == null) {
			insertAtFirst(val);
		}
		Node last = new Node(val);
		tail.next = last;
		tail = last;
		size++;
	}
	
}
