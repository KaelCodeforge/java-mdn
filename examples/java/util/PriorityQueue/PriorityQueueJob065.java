import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Spliterator;
import java.util.TreeSet;

/** PriorityQueue 的常用操作：构造、入队出队、查看、检索、遍历与转数组 */
public class PriorityQueueJob065 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        PriorityQueue<Integer> overview = new PriorityQueue<>();
        overview.offer(5);
        overview.add(1);
        overview.offer(3);
        System.out.println("peek -> " + overview.peek());
        System.out.println("poll -> " + overview.poll());
        List<Integer> rest = new ArrayList<>(overview);
        Collections.sort(rest);
        System.out.println("poll 后剩余元素(排序后) -> " + rest);
        System.out.println("size -> " + overview.size());

        section("constructors-natural");
        PriorityQueue<String> natural = new PriorityQueue<>();
        natural.offer("pear");
        natural.offer("apple");
        natural.offer("banana");
        System.out.println("默认构造按自然顺序 poll -> " + natural.poll());
        PriorityQueue<Integer> capacity = new PriorityQueue<>(2);
        capacity.offer(10);
        capacity.offer(5);
        System.out.println("指定初始容量 poll -> " + capacity.poll());
        try {
            new PriorityQueue<Integer>(0);
        } catch (IllegalArgumentException e) {
            System.out.println("容量 0 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            new PriorityQueue<Integer>(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("容量 -1 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }

        section("constructors-comparator");
        Comparator<Integer> byAbs = Comparator.comparingInt(Math::abs);
        PriorityQueue<Integer> cmp = new PriorityQueue<>(byAbs);
        cmp.offer(-5);
        cmp.offer(2);
        cmp.offer(-1);
        System.out.println("按绝对值最小 poll -> " + cmp.poll());
        PriorityQueue<Integer> cmpCap = new PriorityQueue<>(4, byAbs);
        cmpCap.offer(7);
        cmpCap.offer(-3);
        System.out.println("指定容量 + comparator 的队首 -> " + cmpCap.peek());

        section("constructors-collection");
        PriorityQueue<Integer> fromList = new PriorityQueue<>(Arrays.asList(3, 1, 2));
        System.out.println("从集合构造后依次 poll -> " + fromList.poll() + ", " + fromList.poll() + ", " + fromList.poll());
        try {
            new PriorityQueue<Integer>(Arrays.asList((Integer) null));
        } catch (NullPointerException e) {
            System.out.println("集合含 null 抛: " + e.getClass().getSimpleName());
        }

        section("constructors-copy");
        PriorityQueue<Integer> source = new PriorityQueue<>(Comparator.reverseOrder());
        source.addAll(Arrays.asList(1, 2, 3));
        PriorityQueue<Integer> fromQueue = new PriorityQueue<>(source);
        System.out.println("复制队列沿用同一 comparator -> " + (fromQueue.comparator() == source.comparator()));
        System.out.println("fromQueue.poll() -> " + fromQueue.poll() + "，原队列 size 仍为 " + source.size());
        TreeSet<Integer> sortedSet = new TreeSet<>(Comparator.reverseOrder());
        sortedSet.addAll(Arrays.asList(1, 2, 3));
        PriorityQueue<Integer> fromSortedSet = new PriorityQueue<>(sortedSet);
        System.out.println("从降序 SortedSet 构造后 poll -> " + fromSortedSet.poll());
        try {
            new PriorityQueue<Integer>((PriorityQueue<Integer>) null);
        } catch (NullPointerException e) {
            System.out.println("复制 null 队列抛: " + e.getClass().getSimpleName());
        }

        section("add-basic");
        PriorityQueue<Integer> added = new PriorityQueue<>();
        System.out.println("add(5) -> " + added.add(5));
        System.out.println("add(2) -> " + added.add(2));
        System.out.println("add 后队首 -> " + added.peek());
        System.out.println("add(8) 再 add(1) -> " + added.add(8) + ", " + added.add(1));
        System.out.println("队首变为 -> " + added.peek());

        section("add-exceptions");
        try {
            added.add(null);
        } catch (NullPointerException e) {
            System.out.println("add(null) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        PriorityQueue<Object> mixed = new PriorityQueue<>();
        mixed.add(1);
        try {
            mixed.add("x");
        } catch (ClassCastException e) {
            System.out.println("不可比较的元素抛: " + e.getClass().getSimpleName());
        }

        section("offer-basic");
        PriorityQueue<Integer> offered = new PriorityQueue<>();
        System.out.println("offer(3) -> " + offered.offer(3));
        System.out.println("offer(1) -> " + offered.offer(1));
        System.out.println("offer 后队首 -> " + offered.peek());
        try {
            offered.offer(null);
        } catch (NullPointerException e) {
            System.out.println("offer(null) 抛: " + e.getClass().getSimpleName());
        }

        section("poll-basic");
        PriorityQueue<Integer> polled = new PriorityQueue<>(Arrays.asList(3, 1, 4, 1, 5));
        System.out.println("poll -> " + polled.poll());
        System.out.println("poll -> " + polled.poll());
        System.out.println("poll -> " + polled.poll());
        System.out.println("poll -> " + polled.poll());
        System.out.println("poll -> " + polled.poll());
        System.out.println("空队列 poll -> " + polled.poll());

        section("peek-basic");
        PriorityQueue<Integer> peeked = new PriorityQueue<>(Arrays.asList(4, 2, 5));
        System.out.println("peek -> " + peeked.peek());
        System.out.println("peek 不改变 size -> " + peeked.size());
        System.out.println("仍然 peek 到同一个 -> " + peeked.peek());
        peeked.clear();
        System.out.println("空队列 peek -> " + peeked.peek());

        section("clear-basic");
        PriorityQueue<Integer> cleared = new PriorityQueue<>(Arrays.asList(3, 1, 2));
        cleared.clear();
        System.out.println("clear 后 isEmpty -> " + cleared.isEmpty() + "，size -> " + cleared.size());
        System.out.println("clear 后 peek -> " + cleared.peek() + "，poll -> " + cleared.poll());
        cleared.clear();
        System.out.println("对空队列再 clear 不抛异常，size -> " + cleared.size());

        section("comparator-basic");
        PriorityQueue<Integer> naturalOrder = new PriorityQueue<>();
        System.out.println("自然顺序 comparator() -> " + naturalOrder.comparator());
        Comparator<Integer> descending = Comparator.reverseOrder();
        PriorityQueue<Integer> custom = new PriorityQueue<>(descending);
        System.out.println("自定义 comparator 原样返回 -> " + (custom.comparator() == descending));
        custom.offer(1);
        custom.offer(3);
        custom.offer(2);
        System.out.println("按 comparator 取队首 -> " + custom.peek() + "，poll -> " + custom.poll());

        section("contains-basic");
        PriorityQueue<String> containsQueue = new PriorityQueue<>(Arrays.asList("apple", "banana", "pear"));
        System.out.println("contains(\"banana\") -> " + containsQueue.contains("banana"));
        System.out.println("contains(\"grape\") -> " + containsQueue.contains("grape"));
        System.out.println("contains(null) -> " + containsQueue.contains(null));
        System.out.println("contains(new String(\"pear\")) 按 equals 比较 -> " + containsQueue.contains(new String("pear")));

        section("iterator-basic");
        PriorityQueue<Integer> iterated = new PriorityQueue<>(Arrays.asList(5, 1, 4, 2, 3));
        Iterator<Integer> it = iterated.iterator();
        List<Integer> visited = new ArrayList<>();
        while (it.hasNext()) {
            visited.add(it.next());
        }
        System.out.println("迭代到全部元素 -> " + (visited.size() == iterated.size()));
        Collections.sort(visited);
        System.out.println("排序后的元素集合 -> " + visited);
        boolean exhausted = false;
        try {
            it.next();
        } catch (java.util.NoSuchElementException e) {
            exhausted = true;
        }
        System.out.println("迭代结束后再 next 抛 NoSuchElementException -> " + exhausted);

        section("iterator-remove");
        PriorityQueue<Integer> removable = new PriorityQueue<>(Arrays.asList(4, 1, 3, 2));
        Iterator<Integer> removeIt = removable.iterator();
        while (removeIt.hasNext()) {
            if (removeIt.next().equals(2)) {
                removeIt.remove();
            }
        }
        List<Integer> remain = new ArrayList<>(removable);
        Collections.sort(remain);
        System.out.println("迭代器 remove(2) 后剩余 -> " + remain);
        System.out.println("堆序仍然有效，依次 poll -> " + removable.poll() + ", " + removable.poll() + ", " + removable.poll());

        section("remove-basic");
        PriorityQueue<Integer> removed = new PriorityQueue<>(Arrays.asList(5, 1, 3, 2, 4));
        System.out.println("remove(3) -> " + removed.remove(3));
        System.out.println("再次 remove(3) -> " + removed.remove(3));
        System.out.println("remove(null) -> " + removed.remove(null));
        System.out.println("remove 后 size -> " + removed.size());
        List<Integer> pollOrder = new ArrayList<>();
        while (!removed.isEmpty()) {
            pollOrder.add(removed.poll());
        }
        System.out.println("移除后依次 poll -> " + pollOrder);

        section("size-basic");
        PriorityQueue<Integer> sized = new PriorityQueue<>();
        System.out.println("初始 size -> " + sized.size());
        sized.add(2);
        sized.add(1);
        System.out.println("加入两个后 size -> " + sized.size());
        sized.poll();
        System.out.println("poll 一个后 size -> " + sized.size());
        sized.remove(2);
        System.out.println("移除最后一个后 size -> " + sized.size() + "，isEmpty -> " + sized.isEmpty());

        section("spliterator-basic");
        PriorityQueue<Integer> splQueue = new PriorityQueue<>(Arrays.asList(4, 1, 3, 2));
        Spliterator<Integer> spl = splQueue.spliterator();
        System.out.println("特性含 SIZED/SUBSIZED/NONNULL -> " + spl.hasCharacteristics(Spliterator.SIZED | Spliterator.SUBSIZED | Spliterator.NONNULL));
        System.out.println("estimateSize -> " + spl.estimateSize());
        List<Integer> splSeen = new ArrayList<>();
        spl.forEachRemaining(splSeen::add);
        Collections.sort(splSeen);
        System.out.println("遍历到全部元素(排序后) -> " + splSeen);
        Spliterator<Integer> whole = splQueue.spliterator();
        Spliterator<Integer> left = whole.trySplit();
        List<Integer> splitSeen = new ArrayList<>();
        if (left != null) {
            left.forEachRemaining(splitSeen::add);
        }
        whole.forEachRemaining(splitSeen::add);
        Collections.sort(splitSeen);
        System.out.println("trySplit 非空且合并后仍是全部元素 -> " + (left != null) + "，" + splitSeen);

        section("toArray-no-arg");
        PriorityQueue<Integer> arrayQueue = new PriorityQueue<>(Arrays.asList(3, 1, 2));
        Object[] arr = arrayQueue.toArray();
        System.out.println("运行时类型 -> " + arr.getClass().getSimpleName() + "，长度 -> " + arr.length);
        List<Object> arrList = new ArrayList<>(Arrays.asList(arr));
        Collections.sort(arrList, (a, b) -> ((Integer) a).compareTo((Integer) b));
        System.out.println("元素(排序后) -> " + arrList);
        arr[0] = null;
        System.out.println("修改返回数组不影响队列 -> " + (arrayQueue.size() == 3 && arrayQueue.peek() != null));

        section("toArray-typed");
        PriorityQueue<Integer> typedQueue = new PriorityQueue<>(Arrays.asList(3, 1, 2));
        Integer[] slot = new Integer[5];
        Integer[] returned = typedQueue.toArray(slot);
        System.out.println("放得下时返回原数组 -> " + (returned == slot));
        System.out.println("紧跟末尾的位置置 null -> " + (slot[3] == null));
        List<Integer> slotValues = new ArrayList<>(Arrays.asList(slot).subList(0, 3));
        Collections.sort(slotValues);
        System.out.println("数组中的元素(排序后) -> " + slotValues);
        Integer[] small = new Integer[1];
        Integer[] grown = typedQueue.toArray(small);
        System.out.println("放不下时新分配 -> " + (grown != small) + "，运行时类型 " + grown.getClass().getComponentType().getSimpleName() + "，长度 " + grown.length);

        section("toArray-exceptions");
        try {
            typedQueue.toArray(null);
        } catch (NullPointerException e) {
            System.out.println("toArray(null) 抛: " + e.getClass().getSimpleName());
        }
        try {
            typedQueue.toArray(new String[0]);
        } catch (ArrayStoreException e) {
            System.out.println("元素类型不兼容抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
    }
}
