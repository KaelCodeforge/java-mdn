import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Spliterator;

/** HashSet 的类概述与分配到的成员：构造器、add、clear、clone、contains、isEmpty、iterator、remove、size、spliterator */
public class HashSetJob072 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 用 TreeSet 排好序再打印，避免依赖 HashSet 的迭代顺序 */
    static String sorted(HashSet<String> set) {
        List<String> list = new ArrayList<String>(set);
        java.util.Collections.sort(list, java.util.Comparator.nullsFirst(java.util.Comparator.<String>naturalOrder()));
        return list.toString();
    }

    public static void main(String[] args) throws Exception {
        section("class-overview");
        List<String> words = new ArrayList<String>(Arrays.asList("apple", "banana", "apple", "cherry", "banana"));
        HashSet<String> unique = new HashSet<String>(words);
        System.out.println("5 个词去重后 size=" + unique.size() + "，内容(排序后)=" + sorted(unique));
        System.out.println("重复出现过的 apple 只留一份: " + unique.contains("apple"));
        HashSet<String> withNull = new HashSet<String>();
        withNull.add(null);
        withNull.add("x");
        System.out.println("HashSet 允许 null 元素: contains(null)=" + withNull.contains(null) + "，size=" + withNull.size());

        section("constructors-default");
        HashSet<String> empty = new HashSet<String>();
        System.out.println("默认构造: size=" + empty.size() + "，isEmpty=" + empty.isEmpty());
        System.out.println("默认构造可以放入元素: add 返回 " + empty.add("a"));

        section("constructors-capacity");
        HashSet<String> byCapacity = new HashSet<String>(32);
        byCapacity.add("a");
        HashSet<String> byBoth = new HashSet<String>(64, 0.5f);
        byBoth.add("x");
        System.out.println("指定初始容量 32: " + sorted(byCapacity));
        System.out.println("指定容量 64 与负载因子 0.5: " + sorted(byBoth));

        section("constructors-copy");
        Collection<String> source = new ArrayList<String>(Arrays.asList("a", "b", "a"));
        HashSet<String> copy = new HashSet<String>(source);
        source.add("c");
        System.out.println("从集合复制并去重: " + sorted(copy) + "，size=" + copy.size());
        System.out.println("来源新增 c 后副本仍为: " + sorted(copy));
        try {
            new HashSet<String>((Collection<String>) null);
        } catch (NullPointerException ex) {
            System.out.println("传入 null 集合 -> " + ex.getClass().getSimpleName());
        }

        section("constructors-invalid");
        try {
            new HashSet<String>(-1);
        } catch (IllegalArgumentException ex) {
            System.out.println("初始容量 -1 -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
        }
        try {
            new HashSet<String>(16, 0.0f);
        } catch (IllegalArgumentException ex) {
            System.out.println("负载因子 0 -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
        }
        try {
            new HashSet<String>(-1, 0.5f);
        } catch (IllegalArgumentException ex) {
            System.out.println("容量 -1 且负载因子 0.5 -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
        }

        section("add");
        HashSet<String> set = new HashSet<String>();
        System.out.println("首次 add a: " + set.add("a"));
        System.out.println("再次 add a: " + set.add("a"));
        System.out.println("add null: " + set.add(null));
        System.out.println("结果(排序后): " + sorted(set) + "，size=" + set.size());

        section("clear");
        HashSet<String> cleared = new HashSet<String>(Arrays.asList("a", "b", "c"));
        cleared.clear();
        System.out.println("clear 后: isEmpty=" + cleared.isEmpty() + "，size=" + cleared.size());
        cleared.add("新");
        System.out.println("清空后还能继续 add: " + sorted(cleared));

        section("clone");
        HashSet<String> original = new HashSet<String>();
        original.add("only");
        @SuppressWarnings("unchecked")
        HashSet<String> cloned = (HashSet<String>) original.clone();
        System.out.println("是另一个对象: " + (cloned != original));
        System.out.println("内容相等: " + cloned.equals(original));
        System.out.println("元素本身没有被复制，是同一个实例: " + (cloned.iterator().next() == original.iterator().next()));
        cloned.add("extra");
        System.out.println("改副本不影响原集合: 原集合大小=" + original.size() + "，副本大小=" + cloned.size());

        section("contains");
        HashSet<String> fruits = new HashSet<String>(Arrays.asList("apple", "banana"));
        System.out.println("contains(\"apple\"): " + fruits.contains("apple"));
        System.out.println("contains(\"pear\"): " + fruits.contains("pear"));
        fruits.add(null);
        System.out.println("contains(null) 在加入 null 后: " + fruits.contains(null));
        System.out.println("contains 按 equals 判断，不同对象只要相等也命中: " + new HashSet<String>(Arrays.asList("a")).contains(new String("a")));

        section("isEmpty");
        HashSet<String> emptySet = new HashSet<String>();
        System.out.println("新建: isEmpty=" + emptySet.isEmpty());
        emptySet.add("a");
        System.out.println("add 后: isEmpty=" + emptySet.isEmpty());
        emptySet.remove("a");
        System.out.println("remove 后: isEmpty=" + emptySet.isEmpty());

        section("iterator");
        HashSet<String> iterated = new HashSet<String>(Arrays.asList("c", "a", "b"));
        Iterator<String> it = iterated.iterator();
        List<String> seen = new ArrayList<String>();
        while (it.hasNext()) {
            String next = it.next();
            if (next.equals("a")) {
                it.remove();
            }
            seen.add(next);
        }
        java.util.Collections.sort(seen);
        System.out.println("迭代看到(排序后): " + seen + "，共 " + seen.size() + " 个");
        System.out.println("用迭代器删除 a 后: " + sorted(iterated));
        HashSet<String> failFast = new HashSet<String>(Arrays.asList("a", "b"));
        Iterator<String> it2 = failFast.iterator();
        failFast.add("c");
        try {
            it2.next();
        } catch (java.util.ConcurrentModificationException ex) {
            System.out.println("创建迭代器后修改集合 -> " + ex.getClass().getSimpleName());
        }

        section("remove");
        HashSet<String> removed = new HashSet<String>(Arrays.asList("a", "b", "c"));
        System.out.println("remove(\"b\"): " + removed.remove("b"));
        System.out.println("再 remove(\"b\"): " + removed.remove("b"));
        removed.add(null);
        System.out.println("remove(null): " + removed.remove(null));
        System.out.println("remove 后内容(排序后): " + sorted(removed));

        section("size");
        HashSet<String> sized = new HashSet<String>();
        System.out.println("空集合 size=" + sized.size());
        sized.add("a");
        sized.add("a");
        sized.add("b");
        System.out.println("add a、a、b 后 size=" + sized.size());
        sized.remove("a");
        System.out.println("remove a 后 size=" + sized.size());

        section("spliterator");
        HashSet<String> splSet = new HashSet<String>(Arrays.asList("a", "b", "c"));
        Spliterator<String> sp = splSet.spliterator();
        System.out.println("报告 SIZED: " + sp.hasCharacteristics(Spliterator.SIZED));
        System.out.println("报告 DISTINCT: " + sp.hasCharacteristics(Spliterator.DISTINCT));
        System.out.println("estimateSize 等于 size: " + (sp.estimateSize() == splSet.size()));
        List<String> collected = new ArrayList<String>();
        sp.forEachRemaining(collected::add);
        java.util.Collections.sort(collected);
        System.out.println("遍历得到(排序后): " + collected);

        section("spliterator-late-binding");
        HashSet<String> late = new HashSet<String>();
        late.add("a");
        Spliterator<String> lateSp = late.spliterator();
        late.add("b");
        System.out.println("创建后再 add 的 b，遍历前 estimateSize 已是 " + lateSp.estimateSize());
        List<String> lateCollected = new ArrayList<String>();
        lateSp.forEachRemaining(lateCollected::add);
        java.util.Collections.sort(lateCollected);
        System.out.println("创建后再 add 的 b 也能被遍历到: " + lateCollected);
    }
}
