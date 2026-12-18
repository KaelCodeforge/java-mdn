import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class ArrayDequeJob034 {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static List<String> toList(Iterable<String> it) {
        List<String> out = new ArrayList<>();
        for (String s : it) {
            out.add(s);
        }
        return out;
    }

    public static void main(String[] args) {
        section("constructors-default");
        {
        ArrayDeque<String> empty = new ArrayDeque<>();
        System.out.println("isEmpty -> " + empty.isEmpty());
        System.out.println("size    -> " + empty.size());
        empty.add("x");
        System.out.println("添加后 -> " + empty);

        }
        section("constructors-capacity");
        {
        ArrayDeque<Integer> sized = new ArrayDeque<>(100);
        System.out.println("初始容量 100 的 size -> " + sized.size());
        System.out.println("isEmpty -> " + sized.isEmpty());
        ArrayDeque<Integer> small = new ArrayDeque<>(1);
        for (int i = 0; i < 5; i++) {
            small.add(i);
        }
        System.out.println("小容量自动扩容后 -> " + small);

        }
        section("constructors-collection");
        {
        List<String> source = Arrays.asList("a", "b", "c");
        ArrayDeque<String> copy = new ArrayDeque<>(source);
        System.out.println("内容 -> " + copy);
        System.out.println("第一个 -> " + copy.getFirst() + "，最后一个 -> " + copy.getLast());
        try {
            new ArrayDeque<String>((java.util.Collection<String>) null);
        } catch (NullPointerException ex) {
            System.out.println("collection 为 null -> " + ex.getClass().getName());
        }

        }
        section("add-basic");
        {
        ArrayDeque<String> deque = new ArrayDeque<>();
        System.out.println("add(a) -> " + deque.add("a"));
        System.out.println("add(b) -> " + deque.add("b"));
        System.out.println("结果   -> " + deque + "（加到末尾，等价 addLast）");
        try {
            deque.add(null);
        } catch (NullPointerException ex) {
            System.out.println("add(null) -> " + ex.getClass().getName());
        }

        }
        section("addFirst-basic");
        {
        ArrayDeque<String> deque = new ArrayDeque<>();
        deque.add("b");
        deque.addFirst("a");
        System.out.println("addFirst(a) 后 -> " + deque);
        System.out.println("头部 -> " + deque.peekFirst());
        try {
            deque.addFirst(null);
        } catch (NullPointerException ex) {
            System.out.println("addFirst(null) -> " + ex.getClass().getName());
        }

        }
        section("addLast-basic");
        {
        ArrayDeque<String> deque = new ArrayDeque<>();
        deque.addLast("a");
        deque.addLast("b");
        deque.addLast("c");
        System.out.println("addLast 依次加入 -> " + deque);
        System.out.println("尾部 -> " + deque.peekLast());
        try {
            deque.addLast(null);
        } catch (NullPointerException ex) {
            System.out.println("addLast(null) -> " + ex.getClass().getName());
        }

        }
        section("clear-basic");
        {
        ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
        System.out.println("clear 前 -> " + deque + "，size=" + deque.size());
        deque.clear();
        System.out.println("clear 后 -> " + deque + "，size=" + deque.size() + "，isEmpty=" + deque.isEmpty());

        }
        section("clone-basic");
        {
        ArrayDeque<String> original = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
        ArrayDeque<String> copy = original.clone();
        System.out.println("copy     -> " + copy);
        System.out.println("== original -> " + (copy == original));
        System.out.println("equals?  -> " + copy.equals(original));
        copy.addFirst("z");
        System.out.println("修改 copy 后 copy     -> " + copy);
        System.out.println("修改 copy 后 original -> " + original);

        }
        section("contains-basic");
        {
        ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
        System.out.println("contains(b)    -> " + deque.contains("b"));
        System.out.println("contains(z)    -> " + deque.contains("z"));
        System.out.println("contains(null) -> " + deque.contains(null));

        }
        section("descendingIterator-basic");
        {
        ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
        List<String> reverse = new ArrayList<>();
        Iterator<String> it = deque.descendingIterator();
        while (it.hasNext()) {
            reverse.add(it.next());
        }
        System.out.println("正向 -> " + deque);
        System.out.println("反向 -> " + reverse);

        }
        section("element-basic");
        {
        ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b"));
        System.out.println("element() -> " + deque.element() + "，队列仍为 " + deque);
        deque.clear();
        try {
            deque.element();
        } catch (NoSuchElementException ex) {
            System.out.println("空队列 element() -> " + ex.getClass().getName());
        }

        }
        section("getFirst-basic");
        {
        ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b"));
        System.out.println("getFirst() -> " + deque.getFirst() + "，队列仍为 " + deque);
        deque.clear();
        try {
            deque.getFirst();
        } catch (NoSuchElementException ex) {
            System.out.println("空队列 getFirst() -> " + ex.getClass().getName());
        }

        }
        section("getLast-basic");
        {
        ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b"));
        System.out.println("getLast() -> " + deque.getLast() + "，队列仍为 " + deque);
        deque.clear();
        try {
            deque.getLast();
        } catch (NoSuchElementException ex) {
            System.out.println("空队列 getLast() -> " + ex.getClass().getName());
        }

        }
        section("isEmpty-basic");
        {
        ArrayDeque<String> deque = new ArrayDeque<>();
        System.out.println("新建 -> isEmpty=" + deque.isEmpty());
        deque.add("a");
        System.out.println("add 后 -> isEmpty=" + deque.isEmpty());
        deque.poll();
        System.out.println("poll 后 -> isEmpty=" + deque.isEmpty());

        }
        section("iterator-basic");
        {
        ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
        System.out.println("迭代顺序 -> " + toList(deque));
        Iterator<String> it = deque.iterator();
        while (it.hasNext()) {
            if ("b".equals(it.next())) {
                it.remove();
            }
        }
        System.out.println("iterator.remove 删除 b 后 -> " + deque);

        }
        section("offer-basic");
        {
        ArrayDeque<String> deque = new ArrayDeque<>();
        System.out.println("offer(a) -> " + deque.offer("a"));
        System.out.println("offer(b) -> " + deque.offer("b"));
        System.out.println("结果 -> " + deque);
        try {
            deque.offer(null);
        } catch (NullPointerException ex) {
            System.out.println("offer(null) -> " + ex.getClass().getName());
        }

        }
        section("offerFirst-basic");
        {
        ArrayDeque<String> deque = new ArrayDeque<>();
        deque.offer("b");
        System.out.println("offerFirst(a) -> " + deque.offerFirst("a"));
        System.out.println("结果 -> " + deque);
        try {
            deque.offerFirst(null);
        } catch (NullPointerException ex) {
            System.out.println("offerFirst(null) -> " + ex.getClass().getName());
        }

        }
        section("offerLast-basic");
        {
        ArrayDeque<String> deque = new ArrayDeque<>();
        System.out.println("offerLast(a) -> " + deque.offerLast("a"));
        System.out.println("offerLast(b) -> " + deque.offerLast("b"));
        System.out.println("结果 -> " + deque);
        try {
            deque.offerLast(null);
        } catch (NullPointerException ex) {
            System.out.println("offerLast(null) -> " + ex.getClass().getName());
        }

        }
        section("peek-basic");
        {
        ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b"));
        System.out.println("peek() -> " + deque.peek() + "，队列仍为 " + deque);
        ArrayDeque<String> empty = new ArrayDeque<>();
        System.out.println("空队列 peek() -> " + empty.peek());

        }
        section("peekFirst-basic");
        {
        ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b"));
        System.out.println("peekFirst() -> " + deque.peekFirst() + "，队列仍为 " + deque);
        System.out.println("空队列 peekFirst() -> " + new ArrayDeque<String>().peekFirst());

        }
        section("peekLast-basic");
        {
        ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b"));
        System.out.println("peekLast() -> " + deque.peekLast() + "，队列仍为 " + deque);
        System.out.println("空队列 peekLast() -> " + new ArrayDeque<String>().peekLast());

        }
        section("poll-basic");
        {
        ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
        System.out.println("poll() -> " + deque.poll() + "，剩余 " + deque);
        System.out.println("poll() -> " + deque.poll() + "，剩余 " + deque);
        System.out.println("poll() -> " + deque.poll() + "，剩余 " + deque);
        System.out.println("空队列 poll() -> " + deque.poll());

        }
        section("pollFirst-basic");
        {
        ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
        System.out.println("pollFirst() -> " + deque.pollFirst() + "，剩余 " + deque);
        System.out.println("空队列 pollFirst() -> " + new ArrayDeque<String>().pollFirst());

        }
        section("pollLast-basic");
        {
        ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
        System.out.println("pollLast() -> " + deque.pollLast() + "，剩余 " + deque);
        System.out.println("空队列 pollLast() -> " + new ArrayDeque<String>().pollLast());
        }

        section("class-overview");
        {
            ArrayDeque<String> queue = new ArrayDeque<>();
            queue.offerLast("中间");
            queue.offerFirst("最前");
            queue.offerLast("最后");
            System.out.println("从队头到队尾 -> " + queue);
            queue.push("栈顶");
            System.out.println("push 后 -> " + queue);
            System.out.println("pop -> " + queue.pop() + "，剩余 " + queue);
            System.out.println("poll -> " + queue.poll() + "，剩余 " + queue);
        }
    }
}
