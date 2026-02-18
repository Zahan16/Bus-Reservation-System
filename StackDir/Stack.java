package StackDir;

import LinkedListDir.LinkedList;

public class Stack {
    // * Declare a linked list
    LinkedList linkedList;

    // * Create method (using Constructor)
    public Stack() {
        this.linkedList = new LinkedList();
    }

    // * Push (Insert)
    public void push(String value) {
        try {
            linkedList.insertInLinkedList(value, 0);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // * isEmpty
    private boolean isEmpty(){
        return linkedList.getHead() == null;
    }
    // * Pop (Remove)
    public String pop(){
        String returnValue = "NotFound";
        try {
            if (isEmpty()) {
                System.out.println("Stack is empty");
            } else {
                returnValue = linkedList.getHead().value;
                linkedList.deleteNode(0); // Deleting Head node
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return returnValue;
    }

    // * Peek (Look for last element)
    public String peek(){
        String returnValue = "NotFound";
        try {
            if (!isEmpty()) {
                returnValue = linkedList.getHead().value;
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return returnValue;
    }

    // * Delete Stack
    public void deleteStack(){
        linkedList.setHead(null);
        System.out.println("Stack is deleted");
    }
}
