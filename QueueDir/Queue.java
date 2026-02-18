package QueueDir;

import LinkedListDir.LinkedList;

public class Queue {

    // *  decalre a linked list object
    LinkedList list;

    // * Create queue (using constructor)
    public Queue() {
        list = new LinkedList();
    }

    // * isEmpty
    public boolean isEmpty(){
        return (list.getHead() == null);
    }

    // * enQueue (insert)
    public String enqueue (String value){
        try {
            list.insertInLinkedList(value, list.getSize());
        } catch (Exception e) {
            System.out.println("Error: " + e);
            return null;
        }
        return value;
    }

    // * deQueue (remove element)
    public String dequeue() {
        String value = null;
        try {
            if (isEmpty()) {
                System.out.println("The queue is already empty");
                return value;
            } else {
                value = list.getHead().value;
                list.deleteNode(0);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e);
            return null;
        }
        return value;
    }

    // * peek (view value at the front)
    public String peek() {
        String value = null;
        try {
            if (isEmpty()) {
                System.out.println("The queue is already empty");
                return value;
            } else {
                value = list.getHead().value;
            }
        } catch (Exception e) {
            System.out.println("Error: " + e);
            return null;
        }
        return value;
    }

    //  * delete queue
    public void deleteQueue (){
        try {
            list.setHead(null);
            list.setTail(null);
            list.setSize(0);
            System.out.println("Queue is deleted");
        } catch (Exception e) {
            System.out.println("Error: " + e);
            return;
        }
    }

    // * display all queue elements
    public void display() {
        try {
            list.traverseList();
        } catch (Exception e) {
            System.out.println("Error: " + e);
            return;
        }
    }
    
}
