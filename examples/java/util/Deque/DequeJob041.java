import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class DequeJob041 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static Deque<String> dequeOf(String... items) {
        Deque<String> d = new ArrayDeque<>();
        for (String item : items) {
            d.addLast(item);
        }
        return d;
    }

    public static void main(String[] args) {
        section("class-overview");
        {
        Deque<String> d = new ArrayDeque<>();
        d.addLast("b");
        d.addFirst("a");
        d.addLast("c");
        System.out.println("addFirst(a)、addLast(b)、addLast(c) 后 -> " + d);
        System.out.println("队头 getFirst=" + d.getFirst() + "，队尾 getLast=" + d.getLast());
        System.out.println("队头出队 pollFirst()=" + d.pollFirst() + "，之后 -> " + d);
        System.out.println("队尾出队 pollLast()=" + d.pollLast() + "，之后 -> " + d);
        }
        section("class-stack");
        {
        Deque<String> stack = new ArrayDeque<>();
        stack.push("bottom");
        stack.push("middle");
        stack.push("top");
        System.out.println("push 三次后 -> " + stack);
        System.out.println("peek() -> " + stack.peek());
        System.out.println("pop() -> " + stack.pop() + "，之后 -> " + stack);
        }
        section("class-null");
        {
        Deque<String> d = new ArrayDeque<>();
        try {
            d.addFirst(null);
        } catch (NullPointerException ex) {
            System.out.println("addFirst(null) -> " + ex.getClass().getName() + "（ArrayDeque 不允许 null）");
        }
        System.out.println("空队列 peekFirst() -> " + d.peekFirst() + "，pollFirst() -> " + d.pollFirst());
        }
        section("add-basic");
        {
        Deque<String> d = new ArrayDeque<>();
        System.out.println("add(a) -> " + d.add("a"));
        System.out.println("add(b) -> " + d.add("b"));
        System.out.println("结果 -> " + d + "（加到尾部，等价 addLast）");
        try {
            d.add(null);
        } catch (NullPointerException ex) {
            System.out.println("add(null) -> " + ex.getClass().getName());
        }
        }
        section("addFirst-basic");
        {
        Deque<String> d = dequeOf("b", "c");
        d.addFirst("a");
        System.out.println("addFirst(a) 后 -> " + d);
        System.out.println("头部 -> " + d.peekFirst());
        try {
            d.addFirst(null);
        } catch (NullPointerException ex) {
            System.out.println("addFirst(null) -> " + ex.getClass().getName());
        }
        }
        section("addLast-basic");
        {
        Deque<String> d = dequeOf("a");
        d.addLast("b");
        d.addLast("c");
        System.out.println("addLast 之后 -> " + d);
        System.out.println("尾部 -> " + d.peekLast());
        try {
            d.addLast(null);
        } catch (NullPointerException ex) {
            System.out.println("addLast(null) -> " + ex.getClass().getName());
        }
        }
        section("contains-basic");
        {
        Deque<String> d = dequeOf("a", "b", "c");
        System.out.println("{a,b,c} contains(b) -> " + d.contains("b"));
        System.out.println("contains(z) -> " + d.contains("z"));
        System.out.println("空双端队列 contains(a) -> " + new ArrayDeque<String>().contains("a"));
        Deque<String> dup = dequeOf("a", "a");
        System.out.println("重复元素也存在 -> " + dup.contains("a"));
        }
        section("descendingIterator-basic");
        {
        Deque<String> d = dequeOf("a", "b", "c");
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = d.descendingIterator();
        while (it.hasNext()) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(it.next());
        }
        System.out.println("{a,b,c} descendingIterator -> " + sb + "（从尾到头）");
        System.out.println("原双端队列不变 -> " + d);
        System.out.println("空双端队列 hasNext -> " + new ArrayDeque<String>().descendingIterator().hasNext());
        }
        section("element-basic");
        {
        Deque<String> d = dequeOf("a", "b");
        System.out.println("{a,b} element() -> " + d.element() + "（看队头，不移除）");
        System.out.println("调用后仍为 -> " + d);
        }
        section("element-empty");
        {
        Deque<String> empty = new ArrayDeque<>();
        try {
            empty.element();
        } catch (NoSuchElementException ex) {
            System.out.println("空双端队列 element() -> " + ex.getClass().getName());
        }
        System.out.println("对比 peek() 返回 -> " + empty.peek());
        }
        section("getFirst-basic");
        {
        Deque<String> d = dequeOf("a", "b");
        System.out.println("{a,b} getFirst() -> " + d.getFirst());
        System.out.println("调用后不变 -> " + d);
        }
        section("getFirst-empty");
        {
        Deque<String> empty = new ArrayDeque<>();
        try {
            empty.getFirst();
        } catch (NoSuchElementException ex) {
            System.out.println("空双端队列 getFirst() -> " + ex.getClass().getName());
        }
        System.out.println("对比 peekFirst() 返回 -> " + empty.peekFirst());
        }
        section("getLast-basic");
        {
        Deque<String> d = dequeOf("a", "b");
        System.out.println("{a,b} getLast() -> " + d.getLast());
        System.out.println("调用后不变 -> " + d);
        }
        section("getLast-empty");
        {
        Deque<String> empty = new ArrayDeque<>();
        try {
            empty.getLast();
        } catch (NoSuchElementException ex) {
            System.out.println("空双端队列 getLast() -> " + ex.getClass().getName());
        }
        System.out.println("对比 peekLast() 返回 -> " + empty.peekLast());
        }
        section("iterator-basic");
        {
        Deque<String> d = dequeOf("a", "b", "c");
        StringBuilder sb = new StringBuilder();
        for (String s : d) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(s);
        }
        System.out.println("{a,b,c} iterator -> " + sb + "（从头到尾）");
        System.out.println("空双端队列 hasNext -> " + new ArrayDeque<String>().iterator().hasNext());
        }
        section("offer-basic");
        {
        Deque<String> d = new ArrayDeque<>();
        System.out.println("offer(a) -> " + d.offer("a"));
        System.out.println("offer(b) -> " + d.offer("b"));
        System.out.println("结果 -> " + d + "（加到尾部，等价 offerLast）");
        try {
            d.offer(null);
        } catch (NullPointerException ex) {
            System.out.println("offer(null) -> " + ex.getClass().getName() + "（ArrayDeque 不允许 null）");
        }
        }
        section("offerFirst-basic");
        {
        Deque<String> d = dequeOf("b");
        System.out.println("offerFirst(a) -> " + d.offerFirst("a"));
        System.out.println("结果 -> " + d);
        System.out.println("offerFirst(c) -> " + d.offerFirst("c") + "，结果 -> " + d);
        }
        section("offerLast-basic");
        {
        Deque<String> d = dequeOf("a");
        System.out.println("offerLast(b) -> " + d.offerLast("b"));
        System.out.println("结果 -> " + d);
        try {
            d.offerLast(null);
        } catch (NullPointerException ex) {
            System.out.println("offerLast(null) -> " + ex.getClass().getName());
        }
        }
        section("peek-basic");
        {
        Deque<String> d = dequeOf("a", "b");
        System.out.println("{a,b} peek() -> " + d.peek() + "（看队头，不出队）");
        System.out.println("调用后仍为 -> " + d);
        Deque<String> empty = new ArrayDeque<>();
        System.out.println("空双端队列 peek() -> " + empty.peek());
        }
        section("peekFirst-basic");
        {
        Deque<String> d = dequeOf("a", "b");
        System.out.println("{a,b} peekFirst() -> " + d.peekFirst());
        System.out.println("调用后不变 -> " + d);
        Deque<String> empty = new ArrayDeque<>();
        System.out.println("空双端队列 peekFirst() -> " + empty.peekFirst());
        }
        section("peekLast-basic");
        {
        Deque<String> d = dequeOf("a", "b");
        System.out.println("{a,b} peekLast() -> " + d.peekLast());
        System.out.println("调用后不变 -> " + d);
        Deque<String> empty = new ArrayDeque<>();
        System.out.println("空双端队列 peekLast() -> " + empty.peekLast());
        }
        section("poll-basic");
        {
        Deque<String> d = dequeOf("a", "b");
        System.out.println("{a,b} poll() -> " + d.poll() + "（从头部出队）");
        System.out.println("调用后 -> " + d);
        Deque<String> empty = new ArrayDeque<>();
        System.out.println("空双端队列 poll() -> " + empty.poll());
        }
        section("pollFirst-basic");
        {
        Deque<String> d = dequeOf("a", "b");
        System.out.println("{a,b} pollFirst() -> " + d.pollFirst());
        System.out.println("调用后 -> " + d);
        Deque<String> empty = new ArrayDeque<>();
        System.out.println("空双端队列 pollFirst() -> " + empty.pollFirst());
        }
        section("pollLast-basic");
        {
        Deque<String> d = dequeOf("a", "b");
        System.out.println("{a,b} pollLast() -> " + d.pollLast() + "（从尾部出队）");
        System.out.println("调用后 -> " + d);
        Deque<String> empty = new ArrayDeque<>();
        System.out.println("空双端队列 pollLast() -> " + empty.pollLast());
        }
        section("pop-basic");
        {
        Deque<String> stack = new ArrayDeque<>();
        stack.push("a");
        stack.push("b");
        System.out.println("push(a)、push(b) 后 -> " + stack);
        System.out.println("pop() -> " + stack.pop() + "（栈顶即队头）");
        System.out.println("再 pop() -> " + stack.pop() + "，之后 -> " + stack);
        try {
            stack.pop();
        } catch (NoSuchElementException ex) {
            System.out.println("空双端队列 pop() -> " + ex.getClass().getName());
        }
        }
        section("push-basic");
        {
        Deque<String> stack = new ArrayDeque<>();
        stack.push("a");
        stack.push("b");
        System.out.println("push(a)、push(b) 后 -> " + stack + "（压到头部，后进先出）");
        System.out.println("栈顶 -> " + stack.peekFirst());
        try {
            stack.push(null);
        } catch (NullPointerException ex) {
            System.out.println("push(null) -> " + ex.getClass().getName());
        }
        }
        section("remove-head");
        {
        Deque<String> d = dequeOf("a", "b");
        System.out.println("{a,b} remove() -> " + d.remove() + "（删掉并返回头部，等价 removeFirst）");
        System.out.println("调用后 -> " + d);
        Deque<String> empty = new ArrayDeque<>();
        try {
            empty.remove();
        } catch (NoSuchElementException ex) {
            System.out.println("空双端队列 remove() -> " + ex.getClass().getName());
        }
        }
        section("remove-object");
        {
        Deque<String> d = dequeOf("a", "b", "a");
        System.out.println("{a,b,a} remove(b) -> " + d.remove("b"));
        System.out.println("调用后 -> " + d);
        System.out.println("再 remove(a) -> " + d.remove("a") + "（删第一个匹配的）");
        System.out.println("调用后 -> " + d);
        System.out.println("remove(z) 不存在 -> " + d.remove("z") + "，不变 -> " + d);
        }
        section("removeFirst-basic");
        {
        Deque<String> d = dequeOf("a", "b");
        System.out.println("{a,b} removeFirst() -> " + d.removeFirst());
        System.out.println("调用后 -> " + d);
        Deque<String> empty = new ArrayDeque<>();
        try {
            empty.removeFirst();
        } catch (NoSuchElementException ex) {
            System.out.println("空双端队列 removeFirst() -> " + ex.getClass().getName());
        }
        }
    }
}
