public class CircularQueueMain {
    public static void main(String[] args) {
        CircularQueue queue= new CircularQueue();
        queue.push(1);
        queue.push(2);
        queue.push(3);
        queue.push(4);
        queue.push(5);

        queue.display();
        System.out.print(queue.pop());
        queue.push(100);
        queue.display();
    }
}
