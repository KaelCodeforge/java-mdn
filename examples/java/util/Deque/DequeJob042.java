import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;
import java.util.NoSuchElementException;

public class DequeJob042 {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("removeFirstOccurrence-basic");
        {
        Deque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b", "a", "c", "a"));
        System.out.println("初始 -> " + deque);
        System.out.println("removeFirstOccurrence(a) -> " + deque.removeFirstOccurrence("a"));
        System.out.println("结果 -> " + deque);
        System.out.println("removeFirstOccurrence(z) -> " + deque.removeFirstOccurrence("z"));
        System.out.println("找不到时不变 -> " + deque);

        }
        section("removeFirstOccurrence-null");
        {
        Deque<String> arrayDeque = new ArrayDeque<>(Arrays.asList("x", "y"));
        System.out.println("ArrayDeque removeFirstOccurrence(null) -> "
                + arrayDeque.removeFirstOccurrence(null) + "，内容不变 " + arrayDeque);
        Deque<String> linked = new LinkedList<>(Arrays.asList("x", null, "y", null));
        System.out.println("LinkedList 允许 null 元素 -> " + linked.removeFirstOccurrence(null));
        System.out.println("删掉的是第一个 null -> " + linked);

        }
        section("removeLast-basic");
        {
        Deque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
        System.out.println("removeLast() -> " + deque.removeLast() + "，剩余 " + deque);
        System.out.println("再 removeLast() -> " + deque.removeLast() + "，剩余 " + deque);
        System.out.println("再 removeLast() -> " + deque.removeLast() + "，剩余 " + deque);
        System.out.println("isEmpty -> " + deque.isEmpty());
        try {
            deque.removeLast();
        } catch (NoSuchElementException ex) {
            System.out.println("空队列 removeLast -> " + ex.getClass().getName());
        }
        System.out.println("对照 pollLast 空时 -> " + deque.pollLast());

        }
        section("removeLastOccurrence-basic");
        {
        Deque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b", "a", "c", "a"));
        System.out.println("初始 -> " + deque);
        System.out.println("removeLastOccurrence(a) -> " + deque.removeLastOccurrence("a"));
        System.out.println("结果是最后一个被删掉 -> " + deque);
        System.out.println("removeLastOccurrence(z) -> " + deque.removeLastOccurrence("z"));
        System.out.println("找不到时不变 -> " + deque);

        }
        section("removeLastOccurrence-null");
        {
        Deque<String> arrayDeque = new ArrayDeque<>(Arrays.asList("x", "y"));
        System.out.println("ArrayDeque removeLastOccurrence(null) -> "
                + arrayDeque.removeLastOccurrence(null) + "，内容不变 " + arrayDeque);
        Deque<String> linked = new LinkedList<>(Arrays.asList("x", null, "y", null));
        System.out.println("LinkedList 允许 null 元素 -> " + linked.removeLastOccurrence(null));
        System.out.println("删掉的是最后一个 null -> " + linked);

        }
        section("size-basic");
        {
        Deque<String> deque = new ArrayDeque<>();
        System.out.println("空队列 size -> " + deque.size() + "，isEmpty -> " + deque.isEmpty());
        deque.addLast("a");
        deque.addLast("b");
        deque.addFirst("c");
        System.out.println("加入三个后 size -> " + deque.size() + "，内容 " + deque);
        deque.pollFirst();
        System.out.println("pollFirst 后 size -> " + deque.size() + "，内容 " + deque);
        deque.clear();
        System.out.println("clear 后 size -> " + deque.size());

        }
        section("size-duplicates");
        {
        Deque<String> deque = new LinkedList<>(Arrays.asList("a", "a", "a"));
        System.out.println("三个相同元素 size -> " + deque.size());
        boolean removed = deque.removeFirstOccurrence("a");
        System.out.println("removeFirstOccurrence(a) -> " + removed + "，size -> " + deque.size());
        System.out.println("元素内容 -> " + deque);

        }
    }
}
