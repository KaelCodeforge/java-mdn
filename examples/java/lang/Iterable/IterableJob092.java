import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Spliterator;
import java.util.TreeSet;

/**
 * Iterable 示例：类页概览、iterator、forEach、spliterator。
 */
public class IterableJob092 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        secClassOverview();
        secIteratorManual();
        secIteratorForEach();
        secIteratorIndependent();
        secForEachBasic();
        secForEachOrder();
        secForEachNull();
        secForEachException();
        secSpliteratorDefault();
        secSpliteratorList();
    }

    static void secClassOverview() {
        section("Iterable-class-overview");
        class WordBag implements Iterable<String> {
            private final String[] words;

            WordBag(String... words) {
                this.words = words;
            }

            @Override
            public Iterator<String> iterator() {
                return new Iterator<String>() {
                    private int index = 0;

                    @Override
                    public boolean hasNext() {
                        return index < words.length;
                    }

                    @Override
                    public String next() {
                        return words[index++];
                    }
                };
            }
        }
        WordBag bag = new WordBag("for", "each", "loop");
        StringBuilder joined = new StringBuilder();
        for (String word : bag) {
            joined.append(word).append(' ');
        }
        System.out.println("实现了 Iterable，就能用于 for-each: " + joined.toString().trim());
    }

    static void secIteratorManual() {
        section("iterator-manual");
        class Range implements Iterable<Integer> {
            private final int from;
            private final int to;

            Range(int from, int to) {
                this.from = from;
                this.to = to;
            }

            @Override
            public Iterator<Integer> iterator() {
                return new Iterator<Integer>() {
                    private int current = from;

                    @Override
                    public boolean hasNext() {
                        return current < to;
                    }

                    @Override
                    public Integer next() {
                        return current++;
                    }
                };
            }
        }
        Iterator<Integer> it = new Range(1, 4).iterator();
        while (it.hasNext()) {
            System.out.println("next() = " + it.next());
        }
    }

    static void secIteratorForEach() {
        section("iterator-for-each");
        Iterable<String> words = Arrays.asList("alpha", "beta");
        Iterator<String> iterator = words.iterator();
        System.out.println("hasNext() = " + iterator.hasNext() + ", next() = " + iterator.next());
        StringBuilder all = new StringBuilder();
        for (String word : words) {
            all.append('[').append(word).append(']');
        }
        System.out.println("for-each 遍历结果: " + all);
    }

    static void secIteratorIndependent() {
        section("iterator-independent");
        List<String> list = Arrays.asList("x", "y");
        Iterator<String> first = list.iterator();
        Iterator<String> second = list.iterator();
        System.out.println("first.next() = " + first.next());
        System.out.println("second.next() = " + second.next());
        System.out.println("两次调用返回不同迭代器: " + (first != second));
    }

    static void secForEachBasic() {
        section("forEach-basic");
        List<String> fruits = Arrays.asList("apple", "banana", "cherry");
        fruits.forEach(fruit -> System.out.println("元素: " + fruit));
    }

    static void secForEachOrder() {
        section("forEach-order");
        Set<String> sorted = new TreeSet<String>(Arrays.asList("banana", "apple", "cherry"));
        sorted.forEach(item -> System.out.println("按迭代顺序处理: " + item));
    }

    static void secForEachNull() {
        section("forEach-null");
        List<String> empty = Collections.<String>emptyList();
        try {
            empty.forEach(null);
        } catch (NullPointerException e) {
            System.out.println("空集合传入 null action 也抛 -> " + e.getClass().getSimpleName());
        }
        try {
            Arrays.asList("a", "b").forEach(null);
        } catch (NullPointerException e) {
            System.out.println("非空集合传入 null action 同样抛 -> " + e.getClass().getSimpleName());
        }
    }

    static void secForEachException() {
        section("forEach-exception");
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4);
        List<Integer> visited = new ArrayList<Integer>();
        try {
            numbers.forEach(n -> {
                visited.add(n);
                if (n == 3) {
                    throw new IllegalStateException("遇到 3 停止");
                }
            });
        } catch (IllegalStateException e) {
            System.out.println("动作抛出的异常原样传给调用方: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        System.out.println("异常前已处理的元素: " + visited);
    }

    static void secSpliteratorDefault() {
        section("spliterator-default");
        Iterable<String> bag = new Iterable<String>() {
            @Override
            public Iterator<String> iterator() {
                return Arrays.asList("red", "green", "blue").iterator();
            }
        };
        Spliterator<String> sp = bag.spliterator();
        System.out.println("默认实现的 estimateSize: " + sp.estimateSize());
        System.out.println("默认实现报告 ORDERED: " + sp.hasCharacteristics(Spliterator.ORDERED));
        System.out.println("默认实现报告 SIZED: " + sp.hasCharacteristics(Spliterator.SIZED));
        System.out.println("characteristics 位掩码: " + sp.characteristics());
        sp.forEachRemaining(item -> System.out.println("遍历到: " + item));
    }

    static void secSpliteratorList() {
        section("spliterator-list");
        List<String> list = Arrays.asList("a", "b", "c");
        Spliterator<String> sp = list.spliterator();
        System.out.println("List 的实现: ORDERED=" + sp.hasCharacteristics(Spliterator.ORDERED)
                + ", SIZED=" + sp.hasCharacteristics(Spliterator.SIZED)
                + ", estimateSize=" + sp.estimateSize());
        boolean advanced = sp.tryAdvance(item -> System.out.println("tryAdvance 处理: " + item));
        System.out.println("tryAdvance 返回: " + advanced + "，随后 estimateSize=" + sp.estimateSize());
        StringBuilder rest = new StringBuilder();
        sp.forEachRemaining(item -> rest.append(item).append(' '));
        System.out.println("forEachRemaining 处理剩余元素: " + rest.toString().trim());
    }
}
