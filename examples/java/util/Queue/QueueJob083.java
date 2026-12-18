import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

/**
 * Queue 接口成员示例：add、offer、remove、poll、element、peek。
 */
public class QueueJob083 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static void secClassOverview() {
        section("class-overview");
        Queue<String> queue = new LinkedList<String>();
        queue.offer("甲");
        queue.offer("乙");
        queue.add("丙");
        System.out.println("入队顺序: " + queue);
        System.out.println("peek 队头: " + queue.peek());
        System.out.println("poll 出队: " + queue.poll() + "，剩余: " + queue);
        System.out.println("element 队头: " + queue.element());
        System.out.println("remove 出队: " + queue.remove() + "，剩余: " + queue);
    }

    static void secClassOrdering() {
        section("class-ordering");
        Queue<Integer> priority = new PriorityQueue<Integer>();
        priority.offer(30);
        priority.offer(10);
        priority.offer(20);
        System.out.println("PriorityQueue 优先级顺序出队: " + priority.poll() + ", " + priority.poll() + ", " + priority.poll());
    }

    static void secAddSuccess() {
        section("add-success");
        Queue<String> queue = new LinkedList<String>();
        System.out.println("add 返回: " + queue.add("甲"));
        System.out.println("队列内容: " + queue);
    }

    static void secAddCapacityFull() {
        section("add-capacity-full");
        Queue<String> bounded = new ArrayBlockingQueue<String>(1);
        bounded.add("甲");
        try {
            bounded.add("乙");
        } catch (IllegalStateException e) {
            System.out.println("容量已满 add 抛: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        System.out.println("队列仍为: " + bounded);
    }

    static void secAddNull() {
        section("add-null");
        Queue<String> deque = new ArrayDeque<String>();
        try {
            deque.add(null);
        } catch (NullPointerException e) {
            System.out.println("不接受 null 的队列 add(null) 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secOfferSuccess() {
        section("offer-success");
        Queue<String> queue = new LinkedList<String>();
        System.out.println("offer 返回: " + queue.offer("甲"));
        System.out.println("队列内容: " + queue);
    }

    static void secOfferFull() {
        section("offer-full");
        Queue<String> bounded = new ArrayBlockingQueue<String>(1);
        System.out.println("第一次 offer: " + bounded.offer("甲"));
        System.out.println("满时 offer: " + bounded.offer("乙"));
        System.out.println("队列内容: " + bounded);
    }

    static void secOfferNull() {
        section("offer-null");
        Queue<String> deque = new ArrayDeque<String>();
        try {
            deque.offer(null);
        } catch (NullPointerException e) {
            System.out.println("不接受 null 的队列 offer(null) 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secPollBasic() {
        section("poll-basic");
        Queue<String> queue = new LinkedList<String>();
        queue.offer("甲");
        queue.offer("乙");
        System.out.println("poll 取出: " + queue.poll() + "，剩余: " + queue);
        System.out.println("再 poll: " + queue.poll() + "，剩余: " + queue);
        System.out.println("空队列 poll: " + queue.poll());
    }

    static void secRemoveBasic() {
        section("remove-basic");
        Queue<String> queue = new LinkedList<String>();
        queue.offer("甲");
        queue.offer("乙");
        System.out.println("remove 取出: " + queue.remove() + "，剩余: " + queue);
        System.out.println("再 remove: " + queue.remove() + "，剩余: " + queue);
        try {
            queue.remove();
        } catch (NoSuchElementException e) {
            System.out.println("空队列 remove 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secElementBasic() {
        section("element-basic");
        Queue<String> queue = new LinkedList<String>();
        queue.offer("甲");
        queue.offer("乙");
        System.out.println("element 返回: " + queue.element() + "，队列不变: " + queue);
        System.out.println("连续 element 相同: " + queue.element().equals(queue.element()));
        queue.clear();
        try {
            queue.element();
        } catch (NoSuchElementException e) {
            System.out.println("空队列 element 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secPeekBasic() {
        section("peek-basic");
        Queue<String> queue = new LinkedList<String>();
        System.out.println("空队列 peek: " + queue.peek());
        queue.offer("甲");
        queue.offer("乙");
        System.out.println("peek 返回: " + queue.peek() + "，队列不变: " + queue);
        System.out.println("peek 不取出队头，poll 才取出: " + queue.poll());
    }

    public static void main(String[] args) {
        secClassOverview();
        secClassOrdering();
        secAddSuccess();
        secAddCapacityFull();
        secAddNull();
        secOfferSuccess();
        secOfferFull();
        secOfferNull();
        secPollBasic();
        secRemoveBasic();
        secElementBasic();
        secPeekBasic();
    }
}
