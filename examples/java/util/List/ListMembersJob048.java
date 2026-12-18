import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Spliterator;

/**
 * List 接口各成员页的示例：size/isEmpty/contains/containsAll/iterator/add/remove/
 * addAll/removeAll/retainAll/replaceAll/sort/clear/equals/hashCode/get/set/
 * indexOf/lastIndexOf/listIterator/subList/spliterator。
 */
public class ListMembersJob048 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("size-basic");
        List<String> sizeList = new ArrayList<String>();
        System.out.println("初始 size -> " + sizeList.size());
        sizeList.add("a");
        sizeList.add("b");
        sizeList.add("c");
        System.out.println("添加 3 个元素后 size -> " + sizeList.size());
        sizeList.remove(1);
        System.out.println("remove(1) 后 size -> " + sizeList.size() + "，内容 -> " + sizeList);
        List<String> linked = new LinkedList<String>(Arrays.asList("x", "y"));
        System.out.println("LinkedList 的 size -> " + linked.size());

        section("isEmpty-basic");
        List<String> emptyList = new ArrayList<String>();
        System.out.println("空列表 isEmpty -> " + emptyList.isEmpty());
        emptyList.add("a");
        System.out.println("加入一个元素后 isEmpty -> " + emptyList.isEmpty());
        emptyList.clear();
        System.out.println("clear() 后 isEmpty -> " + emptyList.isEmpty());

        section("contains-basic");
        List<String> containList = new ArrayList<String>(Arrays.asList("apple", "banana", "cherry"));
        System.out.println("contains(\"banana\") -> " + containList.contains("banana"));
        System.out.println("contains(\"grape\")  -> " + containList.contains("grape"));
        containList.add(null);
        System.out.println("contains(null)（允许 null 的列表） -> " + containList.contains(null));

        section("containsAll-basic");
        List<String> containAll = new ArrayList<String>(Arrays.asList("a", "b", "c"));
        System.out.println("containsAll([a, c]) -> " + containAll.containsAll(Arrays.asList("a", "c")));
        System.out.println("containsAll([a, d]) -> " + containAll.containsAll(Arrays.asList("a", "d")));
        System.out.println("containsAll([])     -> " + containAll.containsAll(Collections.<String>emptyList()));

        section("iterator-basic");
        List<String> iterList = new ArrayList<String>(Arrays.asList("a", "b", "c", "d"));
        Iterator<String> it = iterList.iterator();
        StringBuilder seen = new StringBuilder();
        while (it.hasNext()) {
            String cur = it.next();
            seen.append(cur);
            if ("b".equals(cur)) {
                it.remove();
            }
        }
        System.out.println("遍历顺序 -> " + seen);
        System.out.println("迭代中用 it.remove() 删掉 b 后 -> " + iterList);
        List<String> linkedIter = new LinkedList<String>(Arrays.asList("x", "y"));
        Iterator<String> lit = linkedIter.iterator();
        lit.next();
        lit.remove();
        System.out.println("LinkedList 迭代器 remove() 后 -> " + linkedIter);

        section("add-basic");
        List<String> addList = new ArrayList<String>(Arrays.asList("a", "c"));
        boolean appended = addList.add("d");
        System.out.println("add(\"d\") 返回 -> " + appended + "，列表 -> " + addList);
        addList.add(1, "b");
        System.out.println("add(1, \"b\") 插入后列表 -> " + addList);
        addList.add(addList.size(), "e");
        System.out.println("add(size(), \"e\") 相当于追加 -> " + addList);

        section("add-out-of-bounds");
        List<String> addBounds = new ArrayList<String>(Arrays.asList("a", "b"));
        try {
            addBounds.add(5, "x");
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("add(5, \"x\") -> " + ex.getClass().getSimpleName());
        }
        try {
            addBounds.add(-1, "x");
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("add(-1, \"x\") -> " + ex.getClass().getSimpleName());
        }

        section("add-unsupported");
        List<String> readOnlyAdd = Collections.unmodifiableList(new ArrayList<String>(Arrays.asList("a")));
        try {
            readOnlyAdd.add("b");
        } catch (UnsupportedOperationException ex) {
            System.out.println("不可变列表 add(\"b\") -> " + ex.getClass().getSimpleName());
        }
        try {
            readOnlyAdd.add(0, "b");
        } catch (UnsupportedOperationException ex) {
            System.out.println("不可变列表 add(0, \"b\") -> " + ex.getClass().getSimpleName());
        }

        section("remove-basic");
        List<String> removeList = new ArrayList<String>(Arrays.asList("a", "b", "a", "c"));
        boolean removed = removeList.remove("a");
        System.out.println("remove(\"a\") 删除第一个匹配，返回 -> " + removed + "，列表 -> " + removeList);
        boolean missing = removeList.remove("z");
        System.out.println("remove(\"z\") 没有该元素，返回 -> " + missing + "，列表 -> " + removeList);
        String byIndex = removeList.remove(0);
        System.out.println("remove(0) 返回被删元素 -> " + byIndex + "，后面的元素左移 -> " + removeList);

        section("remove-exceptions");
        List<String> removeErr = new ArrayList<String>(Arrays.asList("a", "b"));
        try {
            removeErr.remove(5);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("remove(5) -> " + ex.getClass().getSimpleName());
        }
        List<String> readOnlyRemove = Collections.unmodifiableList(new ArrayList<String>(Arrays.asList("a")));
        try {
            readOnlyRemove.remove("a");
        } catch (UnsupportedOperationException ex) {
            System.out.println("不可变列表 remove(\"a\") -> " + ex.getClass().getSimpleName());
        }

        section("addAll-basic");
        List<String> addAllList = new ArrayList<String>(Arrays.asList("a", "b"));
        boolean changed = addAllList.addAll(Arrays.asList("c", "d"));
        System.out.println("addAll([c, d]) 返回 -> " + changed + "，列表 -> " + addAllList);
        boolean inserted = addAllList.addAll(1, Arrays.asList("x", "y"));
        System.out.println("addAll(1, [x, y]) 返回 -> " + inserted + "，列表 -> " + addAllList);
        boolean emptyChanged = addAllList.addAll(Collections.<String>emptyList());
        System.out.println("addAll(空集合) 返回 -> " + emptyChanged + "，列表 -> " + addAllList);

        section("addAll-out-of-bounds");
        List<String> addAllErr = new ArrayList<String>(Arrays.asList("a", "b"));
        try {
            addAllErr.addAll(3, Arrays.asList("x"));
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("addAll(3, [x]) -> " + ex.getClass().getSimpleName());
        }
        try {
            addAllErr.addAll(0, null);
        } catch (NullPointerException ex) {
            System.out.println("addAll(0, null) -> " + ex.getClass().getSimpleName());
        }

        section("removeAll-basic");
        List<String> removeAllList = new ArrayList<String>(Arrays.asList("a", "b", "c", "b", "d"));
        boolean changedAll = removeAllList.removeAll(Arrays.asList("b", "d"));
        System.out.println("removeAll([b, d]) 返回 -> " + changedAll + "，列表 -> " + removeAllList);
        boolean unchangedAll = removeAllList.removeAll(Arrays.asList("z"));
        System.out.println("removeAll([z]) 没有可删的，返回 -> " + unchangedAll + "，列表 -> " + removeAllList);

        section("retainAll-basic");
        List<String> retainList = new ArrayList<String>(Arrays.asList("a", "b", "c", "d"));
        boolean changedRetain = retainList.retainAll(Arrays.asList("d", "b"));
        System.out.println("retainAll([d, b]) 返回 -> " + changedRetain + "，只留交集并保持原顺序 -> " + retainList);
        boolean sameRetain = retainList.retainAll(Arrays.asList("b", "d"));
        System.out.println("retainAll([b, d]) 结果不变，返回 -> " + sameRetain);

        section("replaceAll-basic");
        List<String> replaceList = new ArrayList<String>(Arrays.asList("a", "b", "c"));
        replaceList.replaceAll(s -> s.toUpperCase());
        System.out.println("replaceAll(转大写) -> " + replaceList);
        List<Integer> numbers = new ArrayList<Integer>(Arrays.asList(1, 2, 3));
        numbers.replaceAll(n -> n * 10);
        System.out.println("replaceAll(每个乘 10) -> " + numbers);

        section("replaceAll-exceptions");
        List<String> replaceErr = new ArrayList<String>(Arrays.asList("a", "b"));
        try {
            replaceErr.replaceAll(null);
        } catch (NullPointerException ex) {
            System.out.println("replaceAll(null) -> " + ex.getClass().getSimpleName());
        }
        List<String> readOnlyReplace = Collections.unmodifiableList(new ArrayList<String>(Arrays.asList("a")));
        try {
            readOnlyReplace.replaceAll(s -> s + "!");
        } catch (UnsupportedOperationException ex) {
            System.out.println("不可变列表 replaceAll -> " + ex.getClass().getSimpleName());
        }

        section("sort-basic");
        List<String> words = new ArrayList<String>(Arrays.asList("banana", "apple", "cherry"));
        words.sort(null);
        System.out.println("sort(null) 按自然顺序 -> " + words);
        List<String> byLength = new ArrayList<String>(Arrays.asList("bbb", "a", "cc"));
        byLength.sort((x, y) -> x.length() - y.length());
        System.out.println("按长度升序 -> " + byLength);
        List<Integer> desc = new ArrayList<Integer>(Arrays.asList(3, 1, 2));
        desc.sort(Collections.reverseOrder());
        System.out.println("reverseOrder(降序) -> " + desc);

        section("sort-stable");
        List<String> stable = new ArrayList<String>(Arrays.asList("bb", "aa", "c", "dd"));
        stable.sort((x, y) -> x.length() - y.length());
        System.out.println("按长度排序（等长保持原相对顺序） -> " + stable);

        section("sort-exceptions");
        List<Object> mixed = new ArrayList<Object>(Arrays.asList("a", Integer.valueOf(1)));
        try {
            mixed.sort(null);
        } catch (ClassCastException ex) {
            System.out.println("不可互相比较的元素 sort(null) -> " + ex.getClass().getSimpleName());
        }
        List<String> readOnlySort = Collections.unmodifiableList(new ArrayList<String>(Arrays.asList("b", "a")));
        try {
            readOnlySort.sort(null);
        } catch (UnsupportedOperationException ex) {
            System.out.println("不可变列表 sort(null) -> " + ex.getClass().getSimpleName());
        }

        section("clear-basic");
        List<String> clearList = new ArrayList<String>(Arrays.asList("a", "b", "c"));
        clearList.clear();
        System.out.println("clear() 后列表 -> " + clearList + "，size -> " + clearList.size() + "，isEmpty -> " + clearList.isEmpty());
        List<String> readOnlyClear = Collections.unmodifiableList(new ArrayList<String>(Arrays.asList("a")));
        try {
            readOnlyClear.clear();
        } catch (UnsupportedOperationException ex) {
            System.out.println("不可变列表 clear() -> " + ex.getClass().getSimpleName());
        }

        section("equals-basic");
        List<String> eqA = new ArrayList<String>(Arrays.asList("x", "y"));
        List<String> eqB = new LinkedList<String>(Arrays.asList("x", "y"));
        List<String> eqC = new ArrayList<String>(Arrays.asList("y", "x"));
        System.out.println("ArrayList 与 LinkedList 同元素同顺序 -> " + eqA.equals(eqB));
        System.out.println("元素相同但顺序不同 -> " + eqA.equals(eqC));
        System.out.println("与自身比较 -> " + eqA.equals(eqA));
        System.out.println("与 null 比较 -> " + eqA.equals(null));
        System.out.println("与 Set 比较（不是 List） -> " + eqA.equals(new HashSet<String>(Arrays.asList("x", "y"))));

        section("hashCode-basic");
        List<String> hashList = new ArrayList<String>(Arrays.asList("a", "b", "c"));
        int manual = 1;
        for (String e : hashList) {
            manual = 31 * manual + (e == null ? 0 : e.hashCode());
        }
        System.out.println("list.hashCode() -> " + hashList.hashCode());
        System.out.println("按公式手算      -> " + manual);
        List<String> sameHash = new LinkedList<String>(Arrays.asList("a", "b", "c"));
        System.out.println("equals 的两个列表 hashCode 相等 -> " + (hashList.hashCode() == sameHash.hashCode()));
        List<String> withNull = new ArrayList<String>(Arrays.asList("a", null));
        int manualNull = 31 * (31 * 1 + "a".hashCode()) + 0;
        System.out.println("含 null 元素按 0 计算 -> " + (withNull.hashCode() == manualNull));

        section("get-basic");
        List<String> getList = new ArrayList<String>(Arrays.asList("a", "b", "c"));
        System.out.println("get(0) -> " + getList.get(0));
        System.out.println("get(2) -> " + getList.get(2));

        section("get-out-of-bounds");
        List<String> getErr = new ArrayList<String>(Arrays.asList("a", "b", "c"));
        try {
            getErr.get(3);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("get(3) -> " + ex.getClass().getSimpleName());
        }
        try {
            getErr.get(-1);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("get(-1) -> " + ex.getClass().getSimpleName());
        }

        section("set-basic");
        List<String> setList = new ArrayList<String>(Arrays.asList("a", "b", "c"));
        String old = setList.set(1, "B");
        System.out.println("set(1, \"B\") 返回旧值 -> " + old + "，列表 -> " + setList);

        section("set-exceptions");
        List<String> setErr = new ArrayList<String>(Arrays.asList("a", "b"));
        try {
            setErr.set(2, "c");
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("set(2, \"c\") -> " + ex.getClass().getSimpleName());
        }
        List<String> readOnlySet = Collections.unmodifiableList(new ArrayList<String>(Arrays.asList("a")));
        try {
            readOnlySet.set(0, "b");
        } catch (UnsupportedOperationException ex) {
            System.out.println("不可变列表 set(0, \"b\") -> " + ex.getClass().getSimpleName());
        }

        section("indexOf-basic");
        List<String> indexList = new ArrayList<String>(Arrays.asList("a", "b", "a", "c"));
        System.out.println("indexOf(\"a\") 第一次出现 -> " + indexList.indexOf("a"));
        System.out.println("indexOf(\"c\") -> " + indexList.indexOf("c"));
        System.out.println("indexOf(\"z\") 不存在 -> " + indexList.indexOf("z"));
        indexList.add(null);
        System.out.println("indexOf(null) -> " + indexList.indexOf(null));

        section("lastIndexOf-basic");
        List<String> lastList = new ArrayList<String>(Arrays.asList("a", "b", "a", "c"));
        System.out.println("lastIndexOf(\"a\") 最后一次出现 -> " + lastList.lastIndexOf("a"));
        System.out.println("lastIndexOf(\"b\") -> " + lastList.lastIndexOf("b"));
        System.out.println("lastIndexOf(\"z\") 不存在 -> " + lastList.lastIndexOf("z"));

        section("listIterator-basic");
        List<String> liList = new ArrayList<String>(Arrays.asList("a", "b", "c"));
        ListIterator<String> li = liList.listIterator();
        StringBuilder forward = new StringBuilder();
        while (li.hasNext()) {
            forward.append(li.next());
        }
        System.out.println("正向 next() -> " + forward);
        StringBuilder backward = new StringBuilder();
        while (li.hasPrevious()) {
            backward.append(li.previous());
        }
        System.out.println("反向 previous() -> " + backward);
        li.next();
        li.set("A");
        System.out.println("回到开头 set(\"A\") 后 -> " + liList);

        section("listIterator-modify");
        List<String> modifyList = new ArrayList<String>(Arrays.asList("a", "c"));
        ListIterator<String> modifyIt = modifyList.listIterator();
        modifyIt.next();
        modifyIt.add("b");
        System.out.println("next() 后 add(\"b\") -> " + modifyList + "，cursor 之后的 next() -> " + modifyIt.next());
        modifyIt.remove();
        System.out.println("紧接着 remove() 删掉刚跳过的 c -> " + modifyList);

        section("listIterator-index");
        List<String> idxList = new ArrayList<String>(Arrays.asList("a", "b", "c"));
        ListIterator<String> fromOne = idxList.listIterator(1);
        System.out.println("listIterator(1).next() -> " + fromOne.next());
        System.out.println("再 previous() -> " + fromOne.previous());
        ListIterator<String> atEnd = idxList.listIterator(idxList.size());
        System.out.println("listIterator(size()).hasNext() -> " + atEnd.hasNext() + "，previous() -> " + atEnd.previous());

        section("listIterator-out-of-bounds");
        List<String> liErr = new ArrayList<String>(Arrays.asList("a", "b"));
        try {
            liErr.listIterator(3);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("listIterator(3) -> " + ex.getClass().getSimpleName());
        }
        try {
            liErr.listIterator(-1);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("listIterator(-1) -> " + ex.getClass().getSimpleName());
        }

        section("subList-basic");
        List<String> subBase = new ArrayList<String>(Arrays.asList("a", "b", "c", "d", "e"));
        List<String> sub = subBase.subList(1, 4);
        System.out.println("subList(1, 4) 含头不含尾 -> " + sub);
        sub.set(0, "B");
        System.out.println("改视图 sub.set(0, \"B\") 原列表 -> " + subBase);
        subBase.set(3, "D");
        System.out.println("改原列表 set(3, \"D\") 视图 -> " + sub);
        sub.clear();
        System.out.println("sub.clear() 删掉整个区间后原列表 -> " + subBase);

        section("subList-empty-and-errors");
        List<String> subErr = new ArrayList<String>(Arrays.asList("a", "b", "c"));
        System.out.println("subList(1, 1) 空区间 -> " + subErr.subList(1, 1));
        try {
            subErr.subList(-1, 2);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("subList(-1, 2) -> " + ex.getClass().getSimpleName());
        }
        try {
            subErr.subList(0, 4);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("subList(0, 4) -> " + ex.getClass().getSimpleName());
        }
        try {
            subErr.subList(2, 1);
        } catch (RuntimeException ex) {
            System.out.println("subList(2, 1) -> " + ex.getClass().getSimpleName());
        }

        section("spliterator-basic");
        List<String> spList = new ArrayList<String>(Arrays.asList("a", "b", "c"));
        Spliterator<String> sp = spList.spliterator();
        System.out.println("SIZED -> " + sp.hasCharacteristics(Spliterator.SIZED));
        System.out.println("ORDERED -> " + sp.hasCharacteristics(Spliterator.ORDERED));
        System.out.println("SUBSIZED -> " + sp.hasCharacteristics(Spliterator.SUBSIZED));
        System.out.println("estimateSize() -> " + sp.estimateSize());
        StringBuilder spSeen = new StringBuilder();
        sp.forEachRemaining(s -> spSeen.append(s));
        System.out.println("forEachRemaining -> " + spSeen);
        Spliterator<String> sp2 = spList.spliterator();
        sp2.tryAdvance(s -> spSeen.append("|").append(s));
        System.out.println("tryAdvance 消费一个后 -> " + spSeen + "，estimateSize() -> " + sp2.estimateSize());
    }
}
