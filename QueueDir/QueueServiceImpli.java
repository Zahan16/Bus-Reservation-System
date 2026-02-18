package QueueDir;

public class QueueServiceImpli implements QueueMngr {
    private Queue queue; // Use your existing Queue class

    public QueueServiceImpli() {
        this.queue = new Queue(); // Initialize the Queue object
    }

    @Override
    public String enqueue(String item) {
        return queue.enqueue(item); // Delegate to Queue's enqueue()
    }

    @Override
    public String dequeue() {
        return queue.dequeue(); // Delegate to Queue's dequeue()
    }

    @Override
    public String peek() {
        return queue.peek(); // Delegate to Queue's peek()
    }

    @Override
    public boolean isEmpty() {
        return queue.isEmpty(); // Delegate to Queue's isEmpty()
    }

    @Override
    public void deleteQueue() {
        queue.deleteQueue(); // Delegate to Queue's deleteQueue()
    }

    @Override
    public void display() {
        queue.display(); // Delegate to Queue's display()
    }
}
