package com.example;

public class Main {
    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();
        dll.insert(10);
        dll.insert(20);
        dll.insert(30);
        dll.printList();
        dll.insertAtFront(5);
        dll.printList();
        dll.insertAtGivenIndex(2, 15);
        dll.printList();
        dll.remove();
        dll.printList();
        dll.removeAtFront();
        dll.printList();
        dll.removeAtGivenIndex(1);
        dll.printList();
    }
}