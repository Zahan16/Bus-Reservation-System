package LinkedListDir;

import StackDir.Node;

public class LinkedList {
    private Node head;
    private Node tail;
    private int size;

    // * Constructor
    public LinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public Node getHead() {
        return head;
    }
    public Node getTail() {
        return tail;
    }
    public int getSize() {
        return size;
    }
    public void setHead(Node head) {
        this.head = head;
    }
    public void setTail(Node tail) {
        this.tail = tail;
    }
    public void setSize(int size) {
        this.size = size;
    }

    // * Method to create linked list
    public Node createSinglyLinkedList(String nodeValue){
        try {
            Node node = new Node();
            node.value = nodeValue;
            node.next = null;

            head = node;
            tail = node;
            size = 1;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return head;
    }


    public void insertInLinkedList(String nodeValue, int location){
        try {
            Node node = new Node();
            node.value = nodeValue;
    
            if (head == null) { // List not created
                createSinglyLinkedList(nodeValue);
                return;
            }
    
            if (location == 0) {
                node.next = head;
                head = node;
            } else if (location >= size) {
                node.next = null;
                tail.next = node;
                tail = node;
            } else { //
                Node tempNode = head;
                int index = 0;
    
                while (index < location - 1){
                    tempNode = tempNode.next;
                    index++;
                }
                Node nextNode = tempNode.next; 
                tempNode.next = node;
                node.next = nextNode;
            }
            size++;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void traverseList(){
        try {
            if (head == null){
                System.out.println("Linked list does not exists");
            } else {
                Node tempNode = head;
                for (int i=0; i < size ; i++) {
                    System.out.print(tempNode.value);
                    if (i != size-1){
                        System.out.print(" -> ");
                    }                
                    tempNode = tempNode.next;
                }
            }
            System.out.println();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void deleteNode(int location){
        try {
            if (head == null) {
                System.out.println("Linked list does not exists");
                return;
            }
    
            if (location == 0) {
                head = head.next;
                size --;
                if (size == 0) {
                    tail = null;
                }
            } else if (location >= size) {
                Node tempNode = head;
                for (int i=0; i < size-1; i++){
                    tempNode = tempNode.next;
                }
    
                if (tempNode == head) {
                    tail = head = null;
                    size--;
                    return;
                }
    
                tempNode.next = null;
                tail = tempNode;
                size--;
            } else {
                Node tempNode = head;
                for (int i=0; i < location-1; i++) {
                    tempNode = tempNode.next;
                }
                tempNode.next = tempNode.next.next;
                size--;
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void searchItem (String valueToSearch){
        try {
            Node tempNode = head;
            for (int i=0; i < size - 1; i++){
                if (tempNode.value == valueToSearch){
                    System.out.println(valueToSearch + " Found on location " + i);
                    return;
                }
                tempNode = tempNode.next;
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
