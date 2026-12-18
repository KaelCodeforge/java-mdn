import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Spliterator;

public class ArrayDequeJob035 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("pop-basic");
        ArrayDeque<String> stack = new ArrayDeque<>();
        stack.push("first");
        stack.push("second");
        stack.push("third");
        System.out.println("push 顺序 first、second、third 后栈顶 -> " + stack.peek());
        System.out.println("pop() -> " + stack.pop());
        System.out.println("再 pop() -> " + stack.pop());
        System.out.println("剩余 -> " + stack);

        section("pop-empty");
        ArrayDeque<String> emptyStack = new ArrayDeque<>();
        try {
            emptyStack.pop();
        } catch (NoSuchElementException ex) {
            System.out.println("空 deque 上 pop() -> " + ex.getClass().getName());
        }

        section("push-basic");
        ArrayDeque<String> pushed = new ArrayDeque<>();
        pushed.push("a");
        pushed.push("b");
        System.out.println("push(\"a\") 再 push(\"b\") -> " + pushed);
        System.out.println("队头 peekFirst() -> " + pushed.peekFirst());
        try {
            pushed.push(null);
        } catch (NullPointerException ex) {
            System.out.println("push(null) -> " + ex.getClass().getName());
        }

        section("remove-basic");
        ArrayDeque<String> queue = new ArrayDeque<>(Arrays.asList("a", "b", "a", "c"));
        System.out.println("remove() 移出并返回队头 -> " + queue.remove());
        System.out.println("队列变为 -> " + queue);
        System.out.println("remove(\"a\") 移除首个 \"a\" -> " + queue.remove("a"));
        System.out.println("队列变为 -> " + queue);
        System.out.println("remove(\"z\")（不存在） -> " + queue.remove("z"));
        try {
            new ArrayDeque<String>().remove();
        } catch (NoSuchElementException ex) {
            System.out.println("空 deque 上 remove() -> " + ex.getClass().getName());
        }

        section("removeFirst-basic");
        ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("head", "middle", "tail"));
        System.out.println("removeFirst() -> " + deque.removeFirst());
        System.out.println("剩余 -> " + deque);
        try {
            new ArrayDeque<String>().removeFirst();
        } catch (NoSuchElementException ex) {
            System.out.println("空 deque 上 removeFirst() -> " + ex.getClass().getName());
        }

        section("removeFirstOccurrence-basic");
        ArrayDeque<String> repeated = new ArrayDeque<>(Arrays.asList("a", "b", "a", "c"));
        System.out.println("removeFirstOccurrence(\"a\") -> " + repeated.removeFirstOccurrence("a"));
        System.out.println("结果 -> " + repeated);
        System.out.println("removeFirstOccurrence(\"z\") -> " + repeated.removeFirstOccurrence("z"));
        System.out.println("removeFirstOccurrence(null) -> " + repeated.removeFirstOccurrence(null));
        System.out.println("deque 未被改动 -> " + repeated);

        section("removeLast-basic");
        ArrayDeque<String> last = new ArrayDeque<>(Arrays.asList("head", "middle", "tail"));
        System.out.println("removeLast() -> " + last.removeLast());
        System.out.println("剩余 -> " + last);
        try {
            new ArrayDeque<String>().removeLast();
        } catch (NoSuchElementException ex) {
            System.out.println("空 deque 上 removeLast() -> " + ex.getClass().getName());
        }

        section("removeLastOccurrence-basic");
        ArrayDeque<String> repeatedLast = new ArrayDeque<>(Arrays.asList("a", "b", "a", "c"));
        System.out.println("removeLastOccurrence(\"a\") -> " + repeatedLast.removeLastOccurrence("a"));
        System.out.println("结果 -> " + repeatedLast);
        System.out.println("removeLastOccurrence(\"z\") -> " + repeatedLast.removeLastOccurrence("z"));
        System.out.println("removeLastOccurrence(null) -> " + repeatedLast.removeLastOccurrence(null));
        System.out.println("deque 未被改动 -> " + repeatedLast);

        section("size-basic");
        ArrayDeque<Integer> sized = new ArrayDeque<>();
        System.out.println("空 deque 的 size() -> " + sized.size());
        sized.addLast(1);
        sized.addLast(2);
        sized.push(0);
        System.out.println("加入 3 个元素后 size() -> " + sized.size());
        sized.removeFirst();
        sized.pollLast();
        System.out.println("移除 2 个元素后 size() -> " + sized.size());

        section("spliterator-basic");
        ArrayDeque<String> source = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
        Spliterator<String> spliterator = source.spliterator();
        System.out.println("ORDERED -> " + spliterator.hasCharacteristics(Spliterator.ORDERED));
        System.out.println("SIZED -> " + spliterator.hasCharacteristics(Spliterator.SIZED));
        System.out.println("SUBSIZED -> " + spliterator.hasCharacteristics(Spliterator.SUBSIZED));
        System.out.println("NONNULL -> " + spliterator.hasCharacteristics(Spliterator.NONNULL));
        System.out.println("estimateSize() -> " + spliterator.estimateSize());
        StringBuilder visited = new StringBuilder();
        spliterator.forEachRemaining(visited::append);
        System.out.println("遍历顺序 -> " + visited);

        section("spliterator-split");
        ArrayDeque<String> splitSource = new ArrayDeque<>(Arrays.asList("a", "b", "c", "d"));
        Spliterator<String> right = splitSource.spliterator();
        Spliterator<String> left = right.trySplit();
        System.out.println("trySplit() 是否切分 -> " + (left != null));
        System.out.println("切分后 part 的 estimateSize() -> " + left.estimateSize());
        System.out.println("切分后剩余 part 的 estimateSize() -> " + right.estimateSize());

        section("toArray-basic");
        ArrayDeque<String> dq = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
        Object[] snapshot = dq.toArray();
        System.out.println("toArray() 内容 -> " + Arrays.toString(snapshot));
        snapshot[0] = "changed";
        System.out.println("修改返回数组不影响 deque -> " + dq);
        String[] typed = dq.toArray(new String[0]);
        System.out.println("toArray(new String[0]) 运行时类型 -> " + typed.getClass().getSimpleName());
        System.out.println("toArray(new String[0]) 内容 -> " + Arrays.toString(typed));

        section("toArray-roomy");
        ArrayDeque<String> roomySource = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
        String[] roomy = new String[] {"x", "x", "x", "x", "x"};
        String[] returned = roomySource.toArray(roomy);
        System.out.println("数组够大时返回同一数组 -> " + (returned == roomy));
        System.out.println("内容 -> " + Arrays.toString(returned));
        System.out.println("紧跟末尾的元素被置 null -> " + (returned[3] == null));
        System.out.println("再后面的元素保持原值 -> " + returned[4]);

        section("toArray-exceptions");
        ArrayDeque<String> stringDeque = new ArrayDeque<>(Arrays.asList("a", "b"));
        try {
            stringDeque.toArray(null);
        } catch (NullPointerException ex) {
            System.out.println("toArray(null) -> " + ex.getClass().getName());
        }
        ArrayDeque<Object> mixed = new ArrayDeque<>();
        mixed.add("a");
        mixed.add(Integer.valueOf(1));
        try {
            mixed.toArray(new String[0]);
        } catch (ArrayStoreException ex) {
            System.out.println("元素类型不兼容的数组 -> " + ex.getClass().getName());
        }
    }
}
