import java.util.LinkedList;
import java.util.Queue;

public class NumberQueue {
    public static void main(String[] args) {

        Queue<Integer> numbers = new LinkedList<>();
        numbers.offer(5);
        numbers.offer(25);
        numbers.offer(30);
        numbers.offer(16);
        System.out.println("queue :"+numbers);

        // removing from the front
        int a = numbers.remove();
       int b = numbers.remove();
       System.out.println("Removed: " + a + " and " + b);

        numbers.add(25);   // joins the rear
        System.out.println("Queue: " + numbers);

        // Add up what is left (empties the queue)
        int sum = 0;
        while (!numbers.isEmpty()) {
            sum += numbers.remove();
        }
        System.out.println("Sum of remaining: " + sum);
    }
}
