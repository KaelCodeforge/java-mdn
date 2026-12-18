import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/**
 * AbstractList 的成员示例：只实现 get/size 得到只读列表，再重写
 * set/add/remove 得到可改列表，并演示各默认实现的行为与边界。
 */
public class AbstractListJob060 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 只实现 get(int) 与 size()：只读列表，其余修改方法沿用 AbstractList 默认抛异常的实现。 */
    static class ReadOnlyList<E> extends AbstractList<E> {
        private final List<E> items;

        ReadOnlyList(List<E> items) {
            this.items = items;
        }

        @Override
        public E get(int index) {
            return items.get(index);
        }

        @Override
        public int size() {
            return items.size();
        }
    }

    /** 可改列表：用 ArrayList 做底层存储，重写 set/add(int, E)/remove(int)，并维护 modCount。 */
    static class ArrayBacked<E> extends AbstractList<E> {
        final List<E> items = new ArrayList<E>();

        ArrayBacked() {
        }

        ArrayBacked(Collection<? extends E> c) {
            items.addAll(c);
        }

        @Override
        public E get(int index) {
            if (index < 0 || index >= items.size()) {
                throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + items.size());
            }
            return items.get(index);
        }

        @Override
        public int size() {
            return items.size();
        }

        @Override
        public E set(int index, E element) {
            return items.set(index, element);
        }

        @Override
        public void add(int index, E element) {
            items.add(index, element);
            modCount++;
        }

        @Override
        public E remove(int index) {
            E old = items.remove(index);
            modCount++;
            return old;
        }

        int modCountValue() {
            return modCount;
        }

        void removeRangePublic(int fromIndex, int toIndex) {
            super.removeRange(fromIndex, toIndex);
        }
    }

    /** 支持 RandomAccess 的可改列表：subList 会返回实现 RandomAccess 的视图。 */
    static class RandomAccessList<E> extends ArrayBacked<E> implements RandomAccess {
        RandomAccessList(Collection<? extends E> c) {
            super(c);
        }
    }

    /** 重写 removeRange 记录调用参数，并委托给 AbstractList 的默认实现。 */
    static class TrackingList<E> extends ArrayBacked<E> {
        int rangeCalls = 0;
        int lastFrom = -1;
        int lastTo = -1;

        TrackingList(Collection<? extends E> c) {
            super(c);
        }

        @Override
        protected void removeRange(int fromIndex, int toIndex) {
            rangeCalls++;
            lastFrom = fromIndex;
            lastTo = toIndex;
            super.removeRange(fromIndex, toIndex);
        }
    }

    static void secConstructor() {
        section("AbstractList-subclass");
        ReadOnlyList<String> readOnly = new ReadOnlyList<String>(Arrays.asList("甲", "乙"));
        System.out.println("只实现 get/size 的列表: " + readOnly + "，size: " + readOnly.size());
        System.out.println("是 List 实例: " + (readOnly instanceof List));
        System.out.println("是 AbstractList 实例: " + (readOnly instanceof AbstractList));
        ArrayBacked<String> empty = new ArrayBacked<String>();
        System.out.println("无参子类构造器: size: " + empty.size() + "，isEmpty: " + empty.isEmpty());
    }

    static void secAddAppend() {
        section("add-append");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙"));
        boolean changed = list.add("丙");
        System.out.println("add(E) 返回: " + changed + "，内容: " + list);
        System.out.println("默认 add(E) 调用了 add(size(), e)，modCount: " + list.modCountValue());
        ReadOnlyList<String> readOnly = new ReadOnlyList<String>(new ArrayList<String>());
        try {
            readOnly.add("甲");
        } catch (UnsupportedOperationException e) {
            System.out.println("只读列表 add(E) 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secAddInsert() {
        section("add-insert");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "丙"));
        list.add(1, "乙");
        System.out.println("在索引 1 插入后: " + list);
        list.add(list.size(), "丁");
        System.out.println("在末尾 size() 处插入后: " + list);
        try {
            list.add(9, "越界");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("越界插入抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        ReadOnlyList<String> readOnly = new ReadOnlyList<String>(new ArrayList<String>());
        try {
            readOnly.add(0, "甲");
        } catch (UnsupportedOperationException e) {
            System.out.println("只读列表 add(int, E) 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secAddAllInsert() {
        section("addAll-insert");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "丁"));
        boolean changed = list.addAll(1, Arrays.asList("乙", "丙"));
        System.out.println("addAll 返回: " + changed + "，内容: " + list);
        boolean empty = list.addAll(0, Collections.<String>emptyList());
        System.out.println("加入空集合返回: " + empty + "，内容不变: " + list);
    }

    static void secAddAllErrors() {
        section("addAll-errors");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙"));
        try {
            list.addAll(5, Arrays.asList("丙"));
        } catch (IndexOutOfBoundsException e) {
            System.out.println("index 越界抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        try {
            list.addAll(0, null);
        } catch (NullPointerException e) {
            System.out.println("collection 为 null 抛: " + e.getClass().getSimpleName());
        }
        ReadOnlyList<String> readOnly = new ReadOnlyList<String>(new ArrayList<String>());
        try {
            readOnly.addAll(0, Arrays.asList("甲", "乙"));
        } catch (UnsupportedOperationException e) {
            System.out.println("只读列表 addAll 抛: " + e.getClass().getSimpleName());
        }
        System.out.println("失败后内容不变: " + readOnly);
    }

    static void secClearModifiable() {
        section("clear-modifiable");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙"));
        list.clear();
        System.out.println("clear 后 size: " + list.size() + "，isEmpty: " + list.isEmpty());
        System.out.println("clear 过程中调用了 removeRange(0, size())，modCount: " + list.modCountValue());
    }

    static void secClearReadOnly() {
        section("clear-readonly");
        ReadOnlyList<String> emptyReadOnly = new ReadOnlyList<String>(new ArrayList<String>());
        emptyReadOnly.clear();
        System.out.println("空只读列表 clear 不抛异常，isEmpty: " + emptyReadOnly.isEmpty());
        List<String> backing = new ArrayList<String>(Arrays.asList("甲", "乙"));
        ReadOnlyList<String> readOnly = new ReadOnlyList<String>(backing);
        try {
            readOnly.clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("非空只读列表 clear 抛: " + e.getClass().getSimpleName());
        }
        System.out.println("底层列表未被改动: " + backing);
    }

    static void secEquals() {
        section("equals-compare");
        List<String> fixed = Arrays.asList("甲", "乙", "丙");
        ArrayBacked<String> ours = new ArrayBacked<String>(fixed);
        System.out.println("与 Arrays.asList 相等: " + ours.equals(fixed));
        System.out.println("与 ArrayList 相等: " + ours.equals(new ArrayList<String>(fixed)));
        System.out.println("与 LinkedList 相等: " + ours.equals(new LinkedList<String>(fixed)));
        System.out.println("顺序不同相等: " + ours.equals(Arrays.asList("乙", "甲", "丙")));
        System.out.println("元素不同相等: " + ours.equals(Arrays.asList("甲", "乙", "丁")));
        System.out.println("长度不同相等: " + ours.equals(Arrays.asList("甲", "乙")));
    }

    static void secEqualsNullAndSelf() {
        section("equals-null-self");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙"));
        System.out.println("list.equals(list): " + list.equals(list));
        System.out.println("list.equals(null): " + list.equals(null));
        System.out.println("list.equals(\"甲\"): " + list.equals("甲"));
        ArrayBacked<String> withNull = new ArrayBacked<String>(Arrays.asList("甲", null));
        System.out.println("含 null 的列表相等: " + withNull.equals(Arrays.asList("甲", null)));
        System.out.println("含 null 与不含 null 相等: " + withNull.equals(Arrays.asList("甲", "乙")));
    }

    static void secGet() {
        section("get-basic");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙"));
        System.out.println("get(0): " + list.get(0));
        System.out.println("get(2): " + list.get(2));
        System.out.println("用 for 循环按 get 遍历: " + list.get(0) + list.get(1) + list.get(2));
        try {
            list.get(3);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("get(size()) 抛: " + e.getClass().getSimpleName());
        }
        try {
            list.get(-1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("get(-1) 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secHashCode() {
        section("hashCode-formula");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("a", "b"));
        System.out.println("[\"a\", \"b\"] 的 hashCode: " + list.hashCode());
        System.out.println("与 ArrayList 相同: " + (list.hashCode() == new ArrayList<String>(Arrays.asList("a", "b")).hashCode()));
        System.out.println("与 Arrays.asList 相同: " + (list.hashCode() == Arrays.asList("a", "b").hashCode()));
        System.out.println("空列表的 hashCode: " + new ArrayBacked<String>().hashCode());
        System.out.println("单个 null 的 hashCode: " + new ArrayBacked<String>(Arrays.asList((String) null)).hashCode());
        System.out.println("手工按 31*h + e.hashCode() 计算: " + (31 * (31 * 1 + "a".hashCode()) + "b".hashCode()));
    }

    static void secIndexOf() {
        section("indexOf-basic");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "甲", "丙"));
        System.out.println("indexOf(\"甲\"): " + list.indexOf("甲"));
        System.out.println("indexOf(\"丙\"): " + list.indexOf("丙"));
        System.out.println("indexOf(\"丁\"): " + list.indexOf("丁"));
        System.out.println("空列表 indexOf: " + new ArrayBacked<String>().indexOf("甲"));
        ArrayBacked<String> withNull = new ArrayBacked<String>(Arrays.asList("甲", null));
        System.out.println("含 null 时 indexOf(null): " + withNull.indexOf(null));
        System.out.println("不含 null 时 indexOf(null): " + list.indexOf(null));
    }

    static void secIterator() {
        section("iterator-basic");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙"));
        Iterator<String> it = list.iterator();
        List<String> seen = new ArrayList<String>();
        while (it.hasNext()) {
            seen.add(it.next());
        }
        System.out.println("依次 next: " + seen);
        System.out.println("遍历结束后 hasNext: " + it.hasNext());
        ArrayBacked<String> empty = new ArrayBacked<String>();
        System.out.println("空列表 hasNext: " + empty.iterator().hasNext());
    }

    static void secIteratorRemove() {
        section("iterator-remove");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙"));
        Iterator<String> it = list.iterator();
        String first = it.next();
        it.remove();
        System.out.println("移除 " + first + " 后: " + list);
        ReadOnlyList<String> readOnly = new ReadOnlyList<String>(Arrays.asList("甲", "乙"));
        Iterator<String> ro = readOnly.iterator();
        ro.next();
        try {
            ro.remove();
        } catch (UnsupportedOperationException e) {
            System.out.println("只读列表的迭代器 remove 抛: " + e.getClass().getSimpleName());
        }
        System.out.println("只读列表内容不变: " + readOnly);
    }

    static void secIteratorCme() {
        section("iterator-cme");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙"));
        Iterator<String> it = list.iterator();
        System.out.println("第一个元素: " + it.next());
        list.add("丁");
        try {
            it.next();
        } catch (ConcurrentModificationException e) {
            System.out.println("迭代期间修改列表，next 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secLastIndexOf() {
        section("lastIndexOf-basic");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "甲", "丙"));
        System.out.println("lastIndexOf(\"甲\"): " + list.lastIndexOf("甲"));
        System.out.println("lastIndexOf(\"乙\"): " + list.lastIndexOf("乙"));
        System.out.println("lastIndexOf(\"丁\"): " + list.lastIndexOf("丁"));
        ArrayBacked<String> withNull = new ArrayBacked<String>(Arrays.asList(null, "甲", null));
        System.out.println("含 null 时 lastIndexOf(null): " + withNull.lastIndexOf(null));
        System.out.println("空列表 lastIndexOf: " + new ArrayBacked<String>().lastIndexOf("甲"));
    }

    static void secListIteratorDefault() {
        section("listIterator-noarg");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙"));
        ListIterator<String> it = list.listIterator();
        System.out.println("起始 nextIndex: " + it.nextIndex() + "，previousIndex: " + it.previousIndex());
        System.out.println("next(): " + it.next());
        System.out.println("调用 next 后 nextIndex: " + it.nextIndex() + "，previousIndex: " + it.previousIndex());
        System.out.println("previous(): " + it.previous());
        System.out.println("回到起点后 hasPrevious: " + it.hasPrevious());
    }

    static void secListIteratorIndexed() {
        section("listIterator-indexed");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙"));
        ListIterator<String> it = list.listIterator(2);
        System.out.println("从索引 2 开始的 next: " + it.next());
        System.out.println("hasNext: " + it.hasNext());
        System.out.println("往回 previous: " + it.previous());
        System.out.println("previous 后 previousIndex: " + it.previousIndex());
        ListIterator<String> atEnd = list.listIterator(list.size());
        System.out.println("listIterator(size()) hasNext: " + atEnd.hasNext() + "，previous: " + atEnd.previous());
    }

    static void secListIteratorErrors() {
        section("listIterator-errors");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙"));
        try {
            list.listIterator(-1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("listIterator(-1) 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        try {
            list.listIterator(3);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("listIterator(size() + 1) 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        ListIterator<String> it = list.listIterator();
        try {
            it.previous();
        } catch (NoSuchElementException e) {
            System.out.println("起点处 previous 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secListIteratorModify() {
        section("listIterator-modify");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙"));
        ListIterator<String> it = list.listIterator();
        it.next();
        it.set("甲改");
        System.out.println("set 后: " + list);
        it.add("新");
        System.out.println("add 后: " + list + "，nextIndex: " + it.nextIndex());
        it.next();
        it.remove();
        System.out.println("remove 后: " + list);
        ReadOnlyList<String> readOnly = new ReadOnlyList<String>(Arrays.asList("甲", "乙"));
        ListIterator<String> ro = readOnly.listIterator();
        ro.next();
        try {
            ro.set("改");
        } catch (UnsupportedOperationException e) {
            System.out.println("只读列表 listIterator.set 抛: " + e.getClass().getSimpleName());
        }
        try {
            ro.add("新");
        } catch (UnsupportedOperationException e) {
            System.out.println("只读列表 listIterator.add 抛: " + e.getClass().getSimpleName());
        }
        try {
            ro.remove();
        } catch (UnsupportedOperationException e) {
            System.out.println("只读列表 listIterator.remove 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secModCount() {
        section("modCount-fail-fast");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙"));
        System.out.println("初始 modCount: " + list.modCountValue());
        Iterator<String> it = list.iterator();
        it.next();
        list.add("丙");
        System.out.println("add 后 modCount: " + list.modCountValue());
        try {
            it.next();
        } catch (ConcurrentModificationException e) {
            System.out.println("modCount 变化后 next 抛: " + e.getClass().getSimpleName());
        }
        ArrayBacked<String> list2 = new ArrayBacked<String>(Arrays.asList("甲", "乙"));
        ListIterator<String> it2 = list2.listIterator();
        it2.next();
        list2.remove(0);
        System.out.println("remove 后 modCount: " + list2.modCountValue());
        try {
            it2.next();
        } catch (ConcurrentModificationException e) {
            System.out.println("remove 后 listIterator.next 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secRemove() {
        section("remove-basic");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙"));
        String removed = list.remove(1);
        System.out.println("remove(1) 返回: " + removed + "，剩余: " + list);
        try {
            list.remove(5);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("remove(5) 抛: " + e.getClass().getSimpleName());
        }
        ReadOnlyList<String> readOnly = new ReadOnlyList<String>(Arrays.asList("甲", "乙"));
        try {
            readOnly.remove(0);
        } catch (UnsupportedOperationException e) {
            System.out.println("只读列表 remove 抛: " + e.getClass().getSimpleName());
        }
        System.out.println("只读列表内容不变: " + readOnly);
    }

    static void secRemoveRange() {
        section("removeRange-basic");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙", "丁", "戊"));
        list.removeRangePublic(1, 3);
        System.out.println("removeRange(1, 3) 后: " + list);
        ArrayBacked<String> same = new ArrayBacked<String>(Arrays.asList("甲", "乙"));
        same.removeRangePublic(1, 1);
        System.out.println("removeRange(1, 1) 无效果: " + same);
    }

    static void secRemoveRangeByClear() {
        section("removeRange-clear");
        TrackingList<String> list = new TrackingList<String>(Arrays.asList("甲", "乙", "丙"));
        list.clear();
        System.out.println("clear 调用 removeRange 次数: " + list.rangeCalls);
        System.out.println("传入范围: (" + list.lastFrom + ", " + list.lastTo + ")");
        System.out.println("clear 后内容: " + list + "，size: " + list.size());
    }

    static void secSet() {
        section("set-basic");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙"));
        String old = list.set(1, "乙改");
        System.out.println("set(1, \"乙改\") 返回旧值: " + old + "，内容: " + list);
        try {
            list.set(3, "越界");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("set(size(), ...) 抛: " + e.getClass().getSimpleName());
        }
        ReadOnlyList<String> readOnly = new ReadOnlyList<String>(Arrays.asList("甲", "乙"));
        try {
            readOnly.set(0, "改");
        } catch (UnsupportedOperationException e) {
            System.out.println("只读列表 set 抛: " + e.getClass().getSimpleName());
        }
        System.out.println("只读列表内容不变: " + readOnly);
    }

    static void secSubListView() {
        section("subList-view");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙", "丁", "戊"));
        List<String> sub = list.subList(1, 4);
        System.out.println("subList(1, 4): " + sub + "，size: " + sub.size());
        sub.set(0, "乙改");
        System.out.println("sub.set(0, \"乙改\") 后底层列表: " + list);
        sub.remove(2);
        System.out.println("sub.remove(2) 后 sub: " + sub + "，底层列表: " + list);
        sub.add("新");
        System.out.println("sub.add(\"新\") 后 sub: " + sub + "，底层列表: " + list);
    }

    static void secSubListRandomAccess() {
        section("subList-random-access");
        RandomAccessList<String> list = new RandomAccessList<String>(Arrays.asList("甲", "乙", "丙"));
        List<String> sub = list.subList(0, 2);
        System.out.println("sub 的类名: " + sub.getClass().getSimpleName());
        System.out.println("sub 实现 RandomAccess: " + (sub instanceof RandomAccess));
        System.out.println("sub 是 AbstractList 子类: " + (sub instanceof AbstractList));
    }

    static void secSubListCme() {
        section("subList-cme");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙", "丁"));
        List<String> sub = list.subList(1, 3);
        list.add("戊");
        try {
            sub.get(0);
        } catch (ConcurrentModificationException e) {
            System.out.println("底层列表结构性修改后 sub.get 抛: " + e.getClass().getSimpleName());
        }
        try {
            sub.size();
        } catch (ConcurrentModificationException e) {
            System.out.println("底层列表结构性修改后 sub.size 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secSubListErrors() {
        section("subList-errors");
        ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙"));
        try {
            list.subList(-1, 2);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("fromIndex < 0 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        try {
            list.subList(0, 4);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("toIndex > size() 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        try {
            list.subList(2, 1);
        } catch (IllegalArgumentException e) {
            System.out.println("fromIndex > toIndex 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        secConstructor();
        secAddAppend();
        secAddInsert();
        secAddAllInsert();
        secAddAllErrors();
        secClearModifiable();
        secClearReadOnly();
        secEquals();
        secEqualsNullAndSelf();
        secGet();
        secHashCode();
        secIndexOf();
        secIterator();
        secIteratorRemove();
        secIteratorCme();
        secLastIndexOf();
        secListIteratorDefault();
        secListIteratorIndexed();
        secListIteratorErrors();
        secListIteratorModify();
        secModCount();
        secRemove();
        secRemoveRange();
        secRemoveRangeByClear();
        secSet();
        secSubListView();
        secSubListRandomAccess();
        secSubListCme();
        secSubListErrors();
    }
}
