import java.util.*;

// LinkedList 的队列/栈/双端操作、删除、修改、大小、Spliterator 与 toArray 示例
public class LinkedListJob31 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {

        section("poll-basic");
        LinkedList<String> queue = new LinkedList<>(Arrays.asList("a", "b", "c"));
        System.out.println("poll() = " + queue.poll());
        System.out.println("poll() 之后的列表 = " + queue);
        System.out.println("再 poll() = " + queue.poll());
        System.out.println("再 poll() = " + queue.poll());
        System.out.println("空列表 poll() = " + queue.poll());
        System.out.println("列表仍为空 = " + queue.isEmpty());

        section("pollFirst-basic");
        LinkedList<String> list = new LinkedList<>(Arrays.asList("first", "middle", "last"));
        System.out.println("pollFirst() = " + list.pollFirst());
        System.out.println("之后 = " + list);
        LinkedList<String> empty = new LinkedList<>();
        System.out.println("空列表 pollFirst() = " + empty.pollFirst());

        section("pollLast-basic");
        LinkedList<String> list2 = new LinkedList<>(Arrays.asList("first", "middle", "last"));
        System.out.println("pollLast() = " + list2.pollLast());
        System.out.println("之后 = " + list2);
        LinkedList<String> empty2 = new LinkedList<>();
        System.out.println("空列表 pollLast() = " + empty2.pollLast());

        section("pop-basic");
        LinkedList<String> stack = new LinkedList<>();
        stack.push("first");
        stack.push("second");
        System.out.println("栈内容（栈顶在前）= " + stack);
        System.out.println("pop() = " + stack.pop());
        System.out.println("pop() 之后 = " + stack);

        section("pop-empty");
        LinkedList<String> emptyStack = new LinkedList<>();
        try {
            emptyStack.pop();
        } catch (NoSuchElementException e) {
            System.out.println("空栈 pop() -> " + e.getClass().getName());
        }

        section("push-basic");
        LinkedList<String> stack2 = new LinkedList<>();
        stack2.push("bottom");
        stack2.push("middle");
        stack2.push("top");
        System.out.println("push 之后（栈顶在前）= " + stack2);
        System.out.println("栈顶 = " + stack2.peekFirst());
        System.out.println("pop() 取出 = " + stack2.pop());
        System.out.println("pop() 之后 = " + stack2);

        section("remove-noarg");
        LinkedList<String> queue2 = new LinkedList<>(Arrays.asList("a", "b", "c"));
        System.out.println("remove() = " + queue2.remove());
        System.out.println("移除后 = " + queue2);

        section("remove-noarg-empty");
        LinkedList<String> emptyQueue = new LinkedList<>();
        try {
            emptyQueue.remove();
        } catch (NoSuchElementException e) {
            System.out.println("空队列 remove() -> " + e.getClass().getName());
        }

        section("remove-object");
        LinkedList<String> list3 = new LinkedList<>(Arrays.asList("a", "b", "a"));
        System.out.println("remove(\"a\") = " + list3.remove("a"));
        System.out.println("移除第一个 a 后 = " + list3);
        System.out.println("remove(\"x\") = " + list3.remove("x"));
        System.out.println("不存在时列表不变 = " + list3);

        section("remove-null");
        LinkedList<String> withNull = new LinkedList<>(Arrays.asList("a", null, "b"));
        System.out.println("remove((Object) null) = " + withNull.remove((Object) null));
        System.out.println("移除 null 后 = " + withNull);

        section("remove-index");
        LinkedList<String> list4 = new LinkedList<>(Arrays.asList("a", "b", "c"));
        System.out.println("remove(1) = " + list4.remove(1));
        System.out.println("移除后 = " + list4);
        System.out.println("remove(0) = " + list4.remove(0));
        System.out.println("移除后 = " + list4);

        section("remove-index-oob");
        LinkedList<String> list5 = new LinkedList<>(Arrays.asList("a", "b"));
        try {
            list5.remove(2);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("remove(2) -> " + e.getClass().getName() + ": " + e.getMessage());
        }
        try {
            list5.remove(-1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("remove(-1) -> " + e.getClass().getName() + ": " + e.getMessage());
        }
        System.out.println("列表未变 = " + list5);

        section("removeFirst-basic");
        LinkedList<String> list6 = new LinkedList<>(Arrays.asList("a", "b", "c"));
        System.out.println("removeFirst() = " + list6.removeFirst());
        System.out.println("之后 = " + list6);

        section("removeFirst-empty");
        LinkedList<String> empty3 = new LinkedList<>();
        try {
            empty3.removeFirst();
        } catch (NoSuchElementException e) {
            System.out.println("空列表 removeFirst() -> " + e.getClass().getName() + ": " + e.getMessage());
        }

        section("removeFirstOccurrence-basic");
        LinkedList<String> list7 = new LinkedList<>(Arrays.asList("a", "b", "a", "b"));
        System.out.println("removeFirstOccurrence(\"a\") = " + list7.removeFirstOccurrence("a"));
        System.out.println("移除最前面的 a 后 = " + list7);
        System.out.println("removeFirstOccurrence(\"x\") = " + list7.removeFirstOccurrence("x"));
        System.out.println("不存在时列表不变 = " + list7);

        section("removeFirstOccurrence-null");
        LinkedList<String> withNull2 = new LinkedList<>(Arrays.asList("a", null, "b", null));
        System.out.println("removeFirstOccurrence(null) = " + withNull2.removeFirstOccurrence(null));
        System.out.println("移除后 = " + withNull2);

        section("removeLast-basic");
        LinkedList<String> list8 = new LinkedList<>(Arrays.asList("a", "b", "c"));
        System.out.println("removeLast() = " + list8.removeLast());
        System.out.println("之后 = " + list8);

        section("removeLast-empty");
        LinkedList<String> empty4 = new LinkedList<>();
        try {
            empty4.removeLast();
        } catch (NoSuchElementException e) {
            System.out.println("空列表 removeLast() -> " + e.getClass().getName() + ": " + e.getMessage());
        }

        section("removeLastOccurrence-basic");
        LinkedList<String> list9 = new LinkedList<>(Arrays.asList("a", "b", "a", "b"));
        System.out.println("removeLastOccurrence(\"b\") = " + list9.removeLastOccurrence("b"));
        System.out.println("移除最后面的 b 后 = " + list9);
        System.out.println("removeLastOccurrence(\"x\") = " + list9.removeLastOccurrence("x"));
        System.out.println("不存在时列表不变 = " + list9);

        section("removeLastOccurrence-null");
        LinkedList<String> withNull3 = new LinkedList<>(Arrays.asList("a", null, "b", null));
        System.out.println("removeLastOccurrence(null) = " + withNull3.removeLastOccurrence(null));
        System.out.println("移除后 = " + withNull3);

        section("set-basic");
        LinkedList<String> list10 = new LinkedList<>(Arrays.asList("a", "b", "c"));
        System.out.println("set(1, \"B\") 返回旧值 = " + list10.set(1, "B"));
        System.out.println("设置后 = " + list10);
        System.out.println("set(0, \"A\") 返回旧值 = " + list10.set(0, "A"));
        System.out.println("设置后 = " + list10);

        section("set-oob");
        LinkedList<String> list11 = new LinkedList<>(Arrays.asList("a", "b"));
        try {
            list11.set(2, "x");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("set(2, \"x\") -> " + e.getClass().getName() + ": " + e.getMessage());
        }
        try {
            list11.set(-1, "x");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("set(-1, \"x\") -> " + e.getClass().getName() + ": " + e.getMessage());
        }
        System.out.println("列表未变 = " + list11);

        section("size-basic");
        LinkedList<String> tracked = new LinkedList<>();
        System.out.println("空列表 size() = " + tracked.size());
        tracked.add("a");
        tracked.add("b");
        tracked.add("c");
        System.out.println("添加 3 个后 size() = " + tracked.size());
        tracked.remove("b");
        System.out.println("移除 1 个后 size() = " + tracked.size());
        tracked.clear();
        System.out.println("clear() 后 size() = " + tracked.size());

        section("spliterator-basic");
        LinkedList<String> list12 = new LinkedList<>(Arrays.asList("a", "b", "c", "d"));
        Spliterator<String> spliterator = list12.spliterator();
        System.out.println("ORDERED = " + spliterator.hasCharacteristics(Spliterator.ORDERED));
        System.out.println("SIZED = " + spliterator.hasCharacteristics(Spliterator.SIZED));
        System.out.println("SUBSIZED = " + spliterator.hasCharacteristics(Spliterator.SUBSIZED));
        System.out.println("estimateSize() = " + spliterator.estimateSize());
        StringBuilder first = new StringBuilder();
        spliterator.tryAdvance(s -> first.append(s));
        System.out.println("tryAdvance 取出 = " + first);
        System.out.println("之后 estimateSize() = " + spliterator.estimateSize());
        StringBuilder rest = new StringBuilder();
        spliterator.forEachRemaining(s -> rest.append(s));
        System.out.println("forEachRemaining 剩余 = " + rest);

        section("spliterator-empty");
        LinkedList<String> emptyList = new LinkedList<>();
        Spliterator<String> emptySpliterator = emptyList.spliterator();
        System.out.println("空列表 estimateSize() = " + emptySpliterator.estimateSize());
        System.out.println("空列表 tryAdvance 返回 = " + emptySpliterator.tryAdvance(s -> { }));

        section("toArray-noarg");
        LinkedList<String> list13 = new LinkedList<>(Arrays.asList("a", "b", "c"));
        Object[] array = list13.toArray();
        System.out.println("toArray() = " + Arrays.toString(array));
        array[0] = "z";
        System.out.println("修改返回数组后列表 = " + list13);

        section("toArray-typed");
        LinkedList<String> list14 = new LinkedList<>(Arrays.asList("a", "b", "c"));
        String[] exact = list14.toArray(new String[0]);
        System.out.println("toArray(new String[0]) = " + Arrays.toString(exact));
        String[] bigger = new String[5];
        Arrays.fill(bigger, "x");
        String[] result = list14.toArray(bigger);
        System.out.println("容量足够时返回同一数组 = " + (result == bigger));
        System.out.println("填充后的数组 = " + Arrays.toString(result));

        section("toArray-null");
        LinkedList<String> list15 = new LinkedList<>(Arrays.asList("a"));
        try {
            list15.toArray(null);
        } catch (NullPointerException e) {
            System.out.println("toArray(null) -> " + e.getClass().getName());
        }

        section("toArray-store");
        LinkedList<Object> mixed = new LinkedList<>(Arrays.asList("a", 1));
        try {
            mixed.toArray(new String[0]);
        } catch (ArrayStoreException e) {
            System.out.println("元素放不进 String[] -> " + e.getClass().getName());
        }
    }
}
