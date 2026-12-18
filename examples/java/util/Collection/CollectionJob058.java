import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Spliterator;
import java.util.stream.Collectors;

/** Collection 接口的成员示例 */
public class CollectionJob058 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        Collection<String> fruits = new ArrayList<String>();
        System.out.println("add apple: " + fruits.add("apple"));
        fruits.add("banana");
        System.out.println("size: " + fruits.size());
        System.out.println("contains banana: " + fruits.contains("banana"));
        fruits.remove("apple");
        System.out.println("remove 后: " + fruits);
        System.out.println("isEmpty: " + fruits.isEmpty());

        section("size");
        Collection<String> withDup = new ArrayList<String>(Arrays.asList("a", "b", "a"));
        System.out.println("size 计入重复元素: " + withDup.size());
        System.out.println("空集合 size: " + new ArrayList<String>().size());

        section("isEmpty");
        Collection<String> empty = new ArrayList<String>();
        System.out.println("新建 isEmpty: " + empty.isEmpty());
        empty.add("x");
        System.out.println("放入元素后 isEmpty: " + empty.isEmpty());

        section("contains");
        Collection<String> c = new ArrayList<String>(Arrays.asList("a", "b"));
        System.out.println("contains b: " + c.contains("b"));
        System.out.println("contains z: " + c.contains("z"));
        System.out.println("contains null: " + c.contains(null));

        section("iterator");
        Collection<String> letters = new ArrayList<String>(Arrays.asList("a", "b", "c"));
        Iterator<String> it = letters.iterator();
        while (it.hasNext()) {
            System.out.println("遍历到: " + it.next());
        }
        Iterator<String> it2 = letters.iterator();
        it2.next();
        it2.remove();
        System.out.println("迭代器 remove 后: " + letters);

        section("to-array");
        Collection<String> words = new ArrayList<String>(Arrays.asList("a", "b"));
        Object[] plain = words.toArray();
        System.out.println("无参 toArray: " + Arrays.toString(plain));
        String[] typed = words.toArray(new String[0]);
        System.out.println("String[]: " + Arrays.toString(typed) + ", 类型 " + typed.getClass().getSimpleName());
        String[] spare = new String[4];
        spare[3] = "旧值";
        String[] reused = words.toArray(spare);
        System.out.println("复用同一数组: " + (reused == spare) + ", 内容 " + Arrays.toString(reused));

        section("add");
        Collection<String> bag = new ArrayList<String>();
        System.out.println("首次 add a: " + bag.add("a"));
        System.out.println("重复 add a: " + bag.add("a") + ", 结果 " + bag);
        Collection<String> fixed = Collections.unmodifiableList(new ArrayList<String>());
        try {
            fixed.add("x");
        } catch (UnsupportedOperationException e) {
            System.out.println("不可修改集合 add 抛: " + e.getClass().getSimpleName());
        }

        section("remove");
        Collection<String> dup = new ArrayList<String>(Arrays.asList("a", "b", "a"));
        System.out.println("remove a: " + dup.remove("a") + ", 结果 " + dup);
        System.out.println("remove z: " + dup.remove("z"));

        section("contains-all");
        Collection<String> all = new ArrayList<String>(Arrays.asList("a", "b", "c"));
        System.out.println("containsAll [a, c]: " + all.containsAll(Arrays.asList("a", "c")));
        System.out.println("containsAll [a, z]: " + all.containsAll(Arrays.asList("a", "z")));
        try {
            all.containsAll(null);
        } catch (NullPointerException e) {
            System.out.println("参数为 null 抛: " + e.getClass().getSimpleName());
        }

        section("add-all");
        Collection<String> target = new ArrayList<String>(Arrays.asList("a"));
        System.out.println("addAll [b, c]: " + target.addAll(Arrays.asList("b", "c")) + ", 结果 " + target);
        System.out.println("addAll 空集合: " + target.addAll(Collections.<String>emptyList()));

        section("remove-all");
        Collection<String> mixed = new ArrayList<String>(Arrays.asList("a", "b", "c", "a"));
        System.out.println("removeAll [a, c]: " + mixed.removeAll(Arrays.asList("a", "c")) + ", 结果 " + mixed);

        section("remove-if");
        Collection<Integer> nums = new ArrayList<Integer>(Arrays.asList(1, 2, 3, 4, 5, 6));
        System.out.println("removeIf 偶数: " + nums.removeIf(n -> n % 2 == 0) + ", 结果 " + nums);
        System.out.println("没有匹配元素: " + nums.removeIf(n -> n > 100));
        try {
            nums.removeIf(null);
        } catch (NullPointerException e) {
            System.out.println("filter 为 null 抛: " + e.getClass().getSimpleName());
        }

        section("retain-all");
        Collection<String> keep = new ArrayList<String>(Arrays.asList("a", "b", "c", "d"));
        System.out.println("retainAll [b, c]: " + keep.retainAll(Arrays.asList("b", "c")) + ", 结果 " + keep);
        System.out.println("再 retainAll 同样集合: " + keep.retainAll(Arrays.asList("b", "c")));

        section("clear");
        Collection<String> gone = new ArrayList<String>(Arrays.asList("a", "b"));
        gone.clear();
        System.out.println("clear 后 isEmpty: " + gone.isEmpty() + ", size: " + gone.size());

        section("equals");
        Collection<String> list1 = new ArrayList<String>(Arrays.asList("x", "y"));
        Collection<String> list2 = new ArrayList<String>(Arrays.asList("x", "y"));
        Collection<String> set = new HashSet<String>(Arrays.asList("y", "x"));
        System.out.println("两个 ArrayList 内容与顺序相同: " + list1.equals(list2));
        System.out.println("ArrayList 与 HashSet: " + list1.equals(set));

        section("hash-code");
        Collection<String> h1 = new HashSet<String>(Arrays.asList("x", "y"));
        Collection<String> h2 = new LinkedHashSet<String>(Arrays.asList("y", "x"));
        System.out.println("同内容的 Set hashCode 相等: " + (h1.hashCode() == h2.hashCode()));
        System.out.println("空集合 hashCode: " + new HashSet<String>().hashCode());
        System.out.println("List 的 hashCode 按顺序累加: " + new ArrayList<String>(Arrays.asList("x", "y")).hashCode());

        section("spliterator");
        Collection<String> spList = new ArrayList<String>(Arrays.asList("a", "b", "c"));
        Spliterator<String> sp = spList.spliterator();
        System.out.println("estimateSize: " + sp.estimateSize());
        System.out.println("SIZED 特性: " + sp.hasCharacteristics(Spliterator.SIZED));
        List<String> seen = new ArrayList<String>();
        sp.forEachRemaining(seen::add);
        System.out.println("forEachRemaining: " + seen);

        section("stream");
        Collection<String> src = Arrays.asList("a", "b", "c");
        List<String> upper = src.stream().map(String::toUpperCase).collect(Collectors.toList());
        System.out.println("stream map: " + upper);
        System.out.println("stream filter count: " + src.stream().filter(s -> s.compareTo("b") > 0).count());

        section("parallel-stream");
        Collection<Integer> numbers = Arrays.asList(5, 1, 4, 2, 3);
        List<Integer> sorted = numbers.parallelStream().sorted().collect(Collectors.toList());
        System.out.println("parallelStream sorted: " + sorted);
        System.out.println("parallelStream sum: " + numbers.parallelStream().mapToInt(Integer::intValue).sum());
    }
}
