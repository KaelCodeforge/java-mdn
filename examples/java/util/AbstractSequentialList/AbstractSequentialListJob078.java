import java.util.AbstractSequentialList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

/**
 * AbstractSequentialList 的成员示例：只实现 listIterator(int) 与 size()，
 * 其余位置访问方法（get/set/add/addAll/remove）都由基类通过列表迭代器实现。
 */
public class AbstractSequentialListJob078 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 用 LinkedList 作为顺序存储；modifiable 为 false 时返回只读的列表迭代器。 */
    static class SeqList<E> extends AbstractSequentialList<E> {
        private final LinkedList<E> backing = new LinkedList<E>();
        private final boolean modifiable;

        SeqList(Collection<? extends E> items, boolean modifiable) {
            backing.addAll(items);
            this.modifiable = modifiable;
        }

        @Override
        public int size() {
            return backing.size();
        }

        @Override
        public ListIterator<E> listIterator(int index) {
            if (index < 0 || index > backing.size()) {
                throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + backing.size());
            }
            ListIterator<E> delegate = backing.listIterator(index);
            return modifiable ? delegate : new ReadOnlyIterator<E>(delegate);
        }
    }

    /** 只读的列表迭代器：遍历委托给底层迭代器，修改操作一律抛异常。 */
    static class ReadOnlyIterator<E> implements ListIterator<E> {
        private final ListIterator<E> delegate;

        ReadOnlyIterator(ListIterator<E> delegate) {
            this.delegate = delegate;
        }

        public boolean hasNext() {
            return delegate.hasNext();
        }

        public E next() {
            return delegate.next();
        }

        public boolean hasPrevious() {
            return delegate.hasPrevious();
        }

        public E previous() {
            return delegate.previous();
        }

        public int nextIndex() {
            return delegate.nextIndex();
        }

        public int previousIndex() {
            return delegate.previousIndex();
        }

        public void remove() {
            throw new UnsupportedOperationException("只读列表的迭代器不支持 remove");
        }

        public void set(E e) {
            throw new UnsupportedOperationException("只读列表的迭代器不支持 set");
        }

        public void add(E e) {
            throw new UnsupportedOperationException("只读列表的迭代器不支持 add");
        }
    }

    static SeqList<String> modifiable(String... items) {
        return new SeqList<String>(Arrays.asList(items), true);
    }

    static SeqList<String> readOnly(String... items) {
        return new SeqList<String>(Arrays.asList(items), false);
    }

    public static void main(String[] args) {
        section("seq-overview");
        SeqList<String> overview = modifiable("甲", "乙", "丙");
        System.out.println("初始内容: " + overview + "，size() = " + overview.size());
        System.out.println("get(1) = " + overview.get(1));
        overview.add(1, "插队");
        System.out.println("add(1, 插队) 后: " + overview);
        overview.set(0, "首");
        System.out.println("set(0, 首) 后: " + overview);
        System.out.println("remove(2) 返回: " + overview.remove(2) + "，剩余: " + overview);

        section("constructor-anon");
        AbstractSequentialList<String> viaAnon = new AbstractSequentialList<String>() {
            private final LinkedList<String> data = new LinkedList<String>(Arrays.asList("x", "y"));

            @Override
            public int size() {
                return data.size();
            }

            @Override
            public ListIterator<String> listIterator(int index) {
                return data.listIterator(index);
            }
        };
        System.out.println("匿名子类初始内容: " + viaAnon);
        viaAnon.add("z");
        System.out.println("add 之后: " + viaAnon);

        section("add-at");
        SeqList<String> list = modifiable("甲", "丙");
        list.add(1, "乙");
        System.out.println("插入索引 1: " + list);
        list.add(list.size(), "丁");
        System.out.println("在 size() 处插入: " + list);
        try {
            list.add(9, "越界");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("越界抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        SeqList<String> fixed = readOnly("甲", "乙");
        try {
            fixed.add(0, "丙");
        } catch (UnsupportedOperationException e) {
            System.out.println("只读迭代器 add 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        System.out.println("只读列表内容不变: " + fixed);

        section("addAll-at");
        SeqList<String> all = modifiable("甲", "丁");
        boolean changed = all.addAll(1, Arrays.asList("乙", "丙"));
        System.out.println("addAll 返回: " + changed + "，结果: " + all);
        System.out.println("空集合 addAll 返回: " + all.addAll(Collections.<String>emptyList()));
        all.addAll(0, Collections.singletonList("头"));
        System.out.println("插到开头: " + all);
        try {
            all.addAll(99, Collections.singletonList("越界"));
        } catch (IndexOutOfBoundsException e) {
            System.out.println("越界抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        SeqList<String> fixedAll = readOnly("甲");
        try {
            fixedAll.addAll(0, Collections.singletonList("乙"));
        } catch (UnsupportedOperationException e) {
            System.out.println("只读迭代器 addAll 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("get-delegate");
        SeqList<String> getList = modifiable("甲", "乙", "丙");
        System.out.println("get(0) = " + getList.get(0));
        System.out.println("get(size() - 1) = " + getList.get(getList.size() - 1));
        try {
            getList.get(3);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("get(size()) 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        try {
            getList.get(-1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("get(-1) 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        SeqList<String> fixedGet = readOnly("甲", "乙");
        System.out.println("只读列表也能 get: " + fixedGet.get(1));

        section("iterator-sequential");
        SeqList<String> iterList = modifiable("甲", "乙", "丙");
        Iterator<String> it = iterList.iterator();
        StringBuilder walked = new StringBuilder();
        while (it.hasNext()) {
            walked.append(it.next());
            if (it.hasNext()) {
                walked.append(",");
            }
        }
        System.out.println("顺序遍历: " + walked);
        Iterator<String> removing = iterList.iterator();
        System.out.println("第一个元素: " + removing.next());
        removing.remove();
        System.out.println("迭代器 remove 后: " + iterList);

        section("listIterator-position");
        SeqList<String> liList = modifiable("甲", "乙", "丙");
        ListIterator<String> li = liList.listIterator(1);
        System.out.println("初始 nextIndex = " + li.nextIndex() + "，previousIndex = " + li.previousIndex());
        System.out.println("next() = " + li.next());
        System.out.println("previous() = " + li.previous());
        System.out.println("hasPrevious = " + li.hasPrevious() + "，hasNext = " + li.hasNext());
        ListIterator<String> atEnd = liList.listIterator(liList.size());
        System.out.println("末尾迭代器 hasNext = " + atEnd.hasNext() + "，previous() = " + atEnd.previous());
        try {
            liList.listIterator(4);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("listIterator(4) 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("remove-at");
        SeqList<String> rmList = modifiable("甲", "乙", "丙");
        String removed = rmList.remove(1);
        System.out.println("remove(1) 返回: " + removed + "，剩余: " + rmList);
        removed = rmList.remove(rmList.size() - 1);
        System.out.println("remove(size() - 1) 返回: " + removed + "，剩余: " + rmList);
        try {
            rmList.remove(5);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("remove(5) 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        SeqList<String> fixedRemove = readOnly("甲", "乙");
        try {
            fixedRemove.remove(0);
        } catch (UnsupportedOperationException e) {
            System.out.println("只读迭代器 remove 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        System.out.println("只读列表内容不变: " + fixedRemove);

        section("set-at");
        SeqList<String> setList = modifiable("甲", "乙", "丙");
        String old = setList.set(1, "改");
        System.out.println("set(1, 改) 返回旧值: " + old + "，现在: " + setList);
        try {
            setList.set(3, "越界");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("set(3) 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        SeqList<String> fixedSet = readOnly("甲", "乙");
        try {
            fixedSet.set(0, "改");
        } catch (UnsupportedOperationException e) {
            System.out.println("只读迭代器 set 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        System.out.println("只读列表内容不变: " + fixedSet);
    }
}
