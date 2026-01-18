import java.util.LinkedList;
import java.util.Queue;

public class RequestLine {
    public static void main(String[] args) {
        Queue<String> q = new LinkedList<>();
        q.add("req1");
        q.add("req2");
        System.out.println(q.poll());
    }
}
