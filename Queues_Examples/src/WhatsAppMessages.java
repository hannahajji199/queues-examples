import java.util.LinkedList;
import java.util.Queue;

public class WhatsAppMessages {
    public static void main(String[] args) {


        Queue<String> Messages=new LinkedList<>();
        Messages.offer("hello");
        Messages.offer("How are you doing to day");
        Messages.offer("Are you coming to nights party");
        Messages.offer("call me if you coming it ");
        System.out.println("messages waiting "+ Messages.size());

        String msg;
        while ((msg=Messages.poll()) !=null){
            System.out.println("Delivered : "+ msg);
        }
        System.out.println("Is the queue empty ?"+Messages.isEmpty());
    }
}
