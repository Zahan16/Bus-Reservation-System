package QueueDir;

public interface QueueMngr {
    String enqueue(String item);
    String dequeue();
    String peek();
    boolean isEmpty();
    void display();
    void deleteQueue();
}
