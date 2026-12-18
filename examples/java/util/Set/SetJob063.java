import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.Spliterator;
import java.util.TreeSet;

/** Set 接口各成员示例：用 LinkedHashSet 保证输出顺序稳定，用 TreeSet 展示有序与类型限制 */
public class SetJob063 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        Set<String> overview = new LinkedHashSet<String>();
        System.out.println("首次 add a -> " + overview.add("a"));
        System.out.println("重复 add a -> " + overview.add("a") + "，内容 -> " + overview);
        overview.addAll(Arrays.asList("b", "c"));
        System.out.println("放完 b、c -> " + overview);
        Set<String> tree = new TreeSet<String>(overview);
        System.out.println("换一种实现 TreeSet，equals -> " + overview.equals(tree) + "（只看元素，不看顺序）");

        section("add-basic");
        Set<String> added = new LinkedHashSet<String>();
        System.out.println("add 新元素 -> " + added.add("x"));
        System.out.println("再次 add 同一元素 -> " + added.add("x"));
        System.out.println("add null -> " + added.add(null));
        System.out.println("内容 -> " + added);
        Set<String> readOnly = Collections.unmodifiableSet(new LinkedHashSet<String>());
        try {
            readOnly.add("x");
        } catch (UnsupportedOperationException ex) {
            System.out.println("不可修改 Set add -> " + ex.getClass().getSimpleName());
        }
        Set<String> sortedAdd = new TreeSet<String>();
        try {
            sortedAdd.add(null);
        } catch (NullPointerException ex) {
            System.out.println("TreeSet add null -> " + ex.getClass().getSimpleName());
        }

        section("addAll-union");
        Set<String> target = new LinkedHashSet<String>(Arrays.asList("a", "b"));
        System.out.println("addAll [b, c] -> " + target.addAll(Arrays.asList("b", "c")) + "，结果 -> " + target);
        System.out.println("addAll 已有元素 [a, b] -> " + target.addAll(Arrays.asList("a", "b")));
        System.out.println("addAll 空集合 -> " + target.addAll(Collections.<String>emptyList()));
        try {
            target.addAll(null);
        } catch (NullPointerException ex) {
            System.out.println("addAll(null) -> " + ex.getClass().getSimpleName());
        }

        section("clear-basic");
        Set<String> cleared = new LinkedHashSet<String>(Arrays.asList("a", "b", "c"));
        System.out.println("clear 前 size -> " + cleared.size());
        cleared.clear();
        System.out.println("clear 后 size -> " + cleared.size() + "，isEmpty -> " + cleared.isEmpty());
        cleared.clear();
        System.out.println("对空 Set 再 clear -> isEmpty " + cleared.isEmpty());
        Set<String> fixedClear = Collections.unmodifiableSet(new LinkedHashSet<String>(Arrays.asList("a")));
        try {
            fixedClear.clear();
        } catch (UnsupportedOperationException ex) {
            System.out.println("不可修改 Set clear -> " + ex.getClass().getSimpleName());
        }

        section("contains-basic");
        Set<String> present = new LinkedHashSet<String>(Arrays.asList("apple", "banana"));
        System.out.println("contains banana -> " + present.contains("banana"));
        System.out.println("contains cherry -> " + present.contains("cherry"));
        System.out.println("contains null -> " + present.contains(null));
        Set<String> sortedContains = new TreeSet<String>(present);
        try {
            sortedContains.contains(Integer.valueOf(1));
        } catch (ClassCastException ex) {
            System.out.println("TreeSet contains 类型不兼容元素 -> " + ex.getClass().getSimpleName());
        }

        section("containsAll-subset");
        Set<String> all = new LinkedHashSet<String>(Arrays.asList("a", "b", "c"));
        System.out.println("containsAll [a, c] -> " + all.containsAll(Arrays.asList("a", "c")));
        System.out.println("containsAll [a, z] -> " + all.containsAll(Arrays.asList("a", "z")));
        System.out.println("containsAll 空集合 -> " + all.containsAll(Collections.<String>emptyList()));
        try {
            all.containsAll(null);
        } catch (NullPointerException ex) {
            System.out.println("containsAll(null) -> " + ex.getClass().getSimpleName());
        }

        section("equals-basic");
        Set<String> linked = new LinkedHashSet<String>(Arrays.asList("a", "b", "c"));
        Set<String> sorted = new TreeSet<String>(Arrays.asList("c", "b", "a"));
        Set<String> hashed = new HashSet<String>(Arrays.asList("b", "c", "a"));
        System.out.println("LinkedHashSet 与 TreeSet equals -> " + linked.equals(sorted));
        System.out.println("LinkedHashSet 与 HashSet equals -> " + linked.equals(hashed));
        System.out.println("元素个数不同 -> " + linked.equals(new TreeSet<String>(Arrays.asList("a", "b"))));
        System.out.println("与 List 比 -> " + linked.equals(new ArrayList<String>(Arrays.asList("a", "b", "c"))));
        System.out.println("与 null 比 -> " + linked.equals(null));

        section("hashCode-sum");
        Set<String> firstHash = new LinkedHashSet<String>(Arrays.asList("a", "b"));
        Set<String> secondHash = new TreeSet<String>(Arrays.asList("b", "a"));
        System.out.println("两种实现的 hashCode 相等 -> " + (firstHash.hashCode() == secondHash.hashCode()));
        System.out.println("等于各元素 hashCode 之和 -> " + (firstHash.hashCode() == "a".hashCode() + "b".hashCode()));
        Set<Integer> ints = new LinkedHashSet<Integer>(Arrays.asList(1, 2, 3));
        System.out.println("[1, 2, 3] 的 hashCode -> " + ints.hashCode());
        Set<Integer> withNull = new LinkedHashSet<Integer>(Arrays.asList(1, null));
        System.out.println("[1, null] 的 hashCode -> " + withNull.hashCode() + "（null 元素按 0 计）");

        section("isEmpty-basic");
        Set<String> emptySet = new LinkedHashSet<String>();
        System.out.println("新建 isEmpty -> " + emptySet.isEmpty());
        emptySet.add("x");
        System.out.println("add 之后 isEmpty -> " + emptySet.isEmpty());
        emptySet.remove("x");
        System.out.println("remove 之后 isEmpty -> " + emptySet.isEmpty());
        System.out.println("与 size() == 0 一致 -> " + (emptySet.size() == 0));

        section("iterator-basic");
        Set<String> lettersIter = new LinkedHashSet<String>(Arrays.asList("a", "b", "c", "d"));
        Iterator<String> it = lettersIter.iterator();
        while (it.hasNext()) {
            String each = it.next();
            System.out.println("遍历到 -> " + each);
            if ("b".equals(each)) {
                it.remove();
            }
        }
        System.out.println("用迭代器删掉 b 后 -> " + lettersIter);
        try {
            for (String each : lettersIter) {
                lettersIter.remove(each);
            }
        } catch (ConcurrentModificationException ex) {
            System.out.println("遍历时直接改 Set -> " + ex.getClass().getSimpleName());
        }

        section("remove-basic");
        Set<String> removed = new LinkedHashSet<String>(Arrays.asList("a", "b", "c"));
        System.out.println("remove b -> " + removed.remove("b") + "，结果 -> " + removed);
        System.out.println("remove z（不存在） -> " + removed.remove("z"));
        Set<String> nulls = new LinkedHashSet<String>();
        nulls.add(null);
        System.out.println("remove null -> " + nulls.remove(null) + "，结果 -> " + nulls);
        Set<String> fixedRemove = Collections.unmodifiableSet(new LinkedHashSet<String>(Arrays.asList("a")));
        try {
            fixedRemove.remove("a");
        } catch (UnsupportedOperationException ex) {
            System.out.println("不可修改 Set remove -> " + ex.getClass().getSimpleName());
        }

        section("removeAll-diff");
        Set<String> diff = new LinkedHashSet<String>(Arrays.asList("a", "b", "c", "d"));
        System.out.println("removeAll [b, d] -> " + diff.removeAll(Arrays.asList("b", "d")) + "，结果 -> " + diff);
        System.out.println("再 removeAll [x]（无交集） -> " + diff.removeAll(Arrays.asList("x")));
        Set<String> left = new LinkedHashSet<String>(Arrays.asList("a", "b", "c"));
        Set<String> right = new LinkedHashSet<String>(Arrays.asList("b", "c", "d"));
        left.removeAll(right);
        System.out.println("两个 Set 的差集（不对称） -> " + left);
        try {
            diff.removeAll(null);
        } catch (NullPointerException ex) {
            System.out.println("removeAll(null) -> " + ex.getClass().getSimpleName());
        }

        section("retainAll-intersect");
        Set<String> keep = new LinkedHashSet<String>(Arrays.asList("a", "b", "c", "d"));
        System.out.println("retainAll [b, d] -> " + keep.retainAll(Arrays.asList("b", "d")) + "，结果 -> " + keep);
        System.out.println("再 retainAll [b, d] -> " + keep.retainAll(Arrays.asList("b", "d")));
        Set<String> inter = new LinkedHashSet<String>(Arrays.asList("a", "b", "c"));
        inter.retainAll(new LinkedHashSet<String>(Arrays.asList("b", "c", "d")));
        System.out.println("两个 Set 的交集 -> " + inter);
        try {
            keep.retainAll(null);
        } catch (NullPointerException ex) {
            System.out.println("retainAll(null) -> " + ex.getClass().getSimpleName());
        }

        section("size-basic");
        Set<String> sized = new LinkedHashSet<String>();
        System.out.println("空 Set size -> " + sized.size());
        sized.add("a");
        sized.add("a");
        sized.add("b");
        System.out.println("add a、a、b 后 size -> " + sized.size());
        sized.remove("a");
        System.out.println("remove a 后 size -> " + sized.size());

        section("spliterator-basic");
        Set<String> split = new LinkedHashSet<String>(Arrays.asList("a", "b", "c"));
        Spliterator<String> sp = split.spliterator();
        System.out.println("报告 DISTINCT -> " + sp.hasCharacteristics(Spliterator.DISTINCT));
        System.out.println("报告 SIZED -> " + sp.hasCharacteristics(Spliterator.SIZED));
        System.out.println("estimateSize -> " + sp.estimateSize());
        List<String> collected = new ArrayList<String>();
        sp.forEachRemaining(collected::add);
        System.out.println("遍历结果 -> " + collected);

        section("toArray-basic");
        Set<String> arrSet = new LinkedHashSet<String>(Arrays.asList("a", "b", "c"));
        Object[] plainArr = arrSet.toArray();
        System.out.println("toArray() -> " + Arrays.toString(plainArr));
        plainArr[0] = "改过";
        System.out.println("改返回数组不影响 Set -> " + arrSet);
        String[] exactInput = new String[3];
        String[] exact = arrSet.toArray(exactInput);
        System.out.println("长度恰好时复用传入数组 -> " + (exact == exactInput) + "，内容 -> " + Arrays.toString(exact));
        String[] spare = new String[5];
        spare[4] = "旧值";
        String[] reused = arrSet.toArray(spare);
        System.out.println("装得下时返回原数组 -> " + (reused == spare) + "，内容 -> " + Arrays.toString(reused));
        String[] small = arrSet.toArray(new String[1]);
        System.out.println("装不下时新分配 -> " + (small == null ? "" : small.getClass().getSimpleName()) + " 长度 " + small.length + "，" + Arrays.toString(small));
        try {
            arrSet.toArray(new Integer[0]);
        } catch (ArrayStoreException ex) {
            System.out.println("元素类型与数组运行时类型不匹配 -> " + ex.getClass().getSimpleName());
        }
        try {
            arrSet.toArray((String[]) null);
        } catch (NullPointerException ex) {
            System.out.println("传入 null 数组 -> " + ex.getClass().getSimpleName());
        }
    }
}
