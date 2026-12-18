import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * AbstractCollection 的骨架实现：只实现 iterator()/size() 得到只读集合，
 * 再重写 add() 得到可改集合；其余方法全部由 AbstractCollection 默认实现提供。
 */
public class AbstractCollectionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 可改集合：iterator()/size() 委托给内部 ArrayList（其迭代器支持 remove），并重写 add。 */
    static class SimpleList<E> extends AbstractCollection<E> {
        final List<E> items = new ArrayList<E>();

        @Override
        public Iterator<E> iterator() {
            return items.iterator();
        }

        @Override
        public int size() {
            return items.size();
        }

        @Override
        public boolean add(E e) {
            items.add(e);
            return true;
        }
    }

    /** 只读集合：只实现 iterator()/size()，返回的迭代器不支持 remove。 */
    static class ReadOnly<E> extends AbstractCollection<E> {
        private final List<E> items;

        ReadOnly(List<E> items) {
            this.items = items;
        }

        @Override
        public Iterator<E> iterator() {
            final Iterator<E> it = items.iterator();
            return new Iterator<E>() {
                public boolean hasNext() {
                    return it.hasNext();
                }

                public E next() {
                    return it.next();
                }
            };
        }

        @Override
        public int size() {
            return items.size();
        }
    }

    /** 去重集合：add 遇到重复元素返回 false，演示 addAll 的返回值语义。 */
    static class UniqueList<E> extends SimpleList<E> {
        @Override
        public boolean add(E e) {
            if (items.contains(e)) {
                return false;
            }
            return super.add(e);
        }
    }

    /** size() 故意返回错误值，演示 size() 只是 toArray 的优化提示。 */
    static class HintSize<E> extends AbstractCollection<E> {
        private final List<E> items;

        HintSize(List<E> items) {
            this.items = items;
        }

        @Override
        public Iterator<E> iterator() {
            return items.iterator();
        }

        @Override
        public int size() {
            return 1;
        }
    }

    static void secConstructor() {
        section("AbstractCollection-subclass");
        AbstractCollection<String> simple = new SimpleList<String>();
        simple.add("甲");
        System.out.println("可改集合 size: " + simple.size() + "，toString: " + simple);
        ReadOnly<String> readOnly = new ReadOnly<String>(Arrays.asList("乙", "丙"));
        System.out.println("只读集合 size: " + readOnly.size() + "，toString: " + readOnly);
        AbstractCollection<String> anonymous = new AbstractCollection<String>() {
            public Iterator<String> iterator() {
                return Collections.<String>emptyList().iterator();
            }

            public int size() {
                return 0;
            }
        };
        System.out.println("匿名子类 isEmpty: " + anonymous.isEmpty() + "，toString: " + anonymous);
    }

    static void secAddUnsupported() {
        section("add-unsupported");
        ReadOnly<String> unmodifiable = new ReadOnly<String>(new ArrayList<String>());
        try {
            unmodifiable.add("丁");
        } catch (UnsupportedOperationException e) {
            System.out.println("默认 add 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        System.out.println("抛异常后集合仍为空: " + unmodifiable.isEmpty());
    }

    static void secAddSupported() {
        section("add-supported");
        SimpleList<String> modifiable = new SimpleList<String>();
        System.out.println("add 返回: " + modifiable.add("甲") + "，内容: " + modifiable);
        System.out.println("重复 add 仍返回: " + modifiable.add("甲") + "，内容: " + modifiable);
        SimpleList<Object> withNull = new SimpleList<Object>();
        System.out.println("add(null) 返回: " + withNull.add(null) + "，size: " + withNull.size());
    }

    static void secAddAllModified() {
        section("addAll-modified");
        SimpleList<String> target = new SimpleList<String>();
        boolean changed = target.addAll(Arrays.asList("甲", "乙", "丙"));
        System.out.println("addAll 返回: " + changed + "，内容: " + target);
        System.out.println("全部重复时 addAll 返回: " + target.addAll(Arrays.asList("甲", "乙")) + "，内容: " + target);
    }

    static void secAddAllPartial() {
        section("addAll-partial");
        UniqueList<String> unique = new UniqueList<String>();
        unique.add("甲");
        System.out.println("有新增时返回: " + unique.addAll(Arrays.asList("甲", "乙", "甲")) + "，内容: " + unique);
        System.out.println("全被 add 拒绝时返回: " + unique.addAll(Arrays.asList("甲", "乙")) + "，内容: " + unique);
    }

    static void secAddAllReadonly() {
        section("addAll-readonly");
        ReadOnly<String> readOnly = new ReadOnly<String>(new ArrayList<String>());
        System.out.println("只读集合加空集合返回: " + readOnly.addAll(Collections.<String>emptyList()));
        try {
            readOnly.addAll(Arrays.asList("甲"));
        } catch (UnsupportedOperationException e) {
            System.out.println("只读集合加非空集合抛: " + e.getClass().getSimpleName());
        }
    }

    static void secClearModifiable() {
        section("clear-modifiable");
        SimpleList<String> list = new SimpleList<String>();
        list.addAll(Arrays.asList("甲", "乙", "丙"));
        list.clear();
        System.out.println("clear 后 size: " + list.size() + "，isEmpty: " + list.isEmpty());
    }

    static void secClearReadonly() {
        section("clear-readonly");
        List<String> backing = new ArrayList<String>(Arrays.asList("甲", "乙"));
        ReadOnly<String> empty = new ReadOnly<String>(new ArrayList<String>());
        empty.clear();
        System.out.println("空只读集合 clear 不抛异常，isEmpty: " + empty.isEmpty());
        ReadOnly<String> readOnly = new ReadOnly<String>(backing);
        try {
            readOnly.clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("非空只读集合 clear 抛: " + e.getClass().getSimpleName());
        }
        System.out.println("底层列表未被改动: " + backing);
    }

    static void secContainsBasic() {
        section("contains-basic");
        SimpleList<String> list = new SimpleList<String>();
        list.addAll(Arrays.asList("甲", "乙", "丙"));
        System.out.println("contains(乙): " + list.contains("乙"));
        System.out.println("contains(丁): " + list.contains("丁"));
        System.out.println("空集合 contains: " + new SimpleList<String>().contains("甲"));
    }

    static void secContainsNull() {
        section("contains-null");
        SimpleList<String> withNull = new SimpleList<String>();
        withNull.addAll(Arrays.asList("甲", null));
        System.out.println("含 null 时 contains(null): " + withNull.contains(null));
        System.out.println("不含 null 时 contains(null): " + new SimpleList<String>().contains(null));
        System.out.println("含 null 时 contains(甲): " + withNull.contains("甲"));
    }

    static void secContainsAllTrue() {
        section("containsAll-true");
        ReadOnly<String> readOnly = new ReadOnly<String>(Arrays.asList("甲", "乙", "丙"));
        System.out.println("全部包含: " + readOnly.containsAll(Arrays.asList("甲", "丙")));
        System.out.println("空集合恒包含: " + readOnly.containsAll(Collections.<String>emptyList()));
        System.out.println("有一个不包含: " + readOnly.containsAll(Arrays.asList("甲", "丁")));
    }

    static void secContainsAllNpe() {
        section("containsAll-npe");
        ReadOnly<String> readOnly = new ReadOnly<String>(Arrays.asList("甲"));
        try {
            readOnly.containsAll(null);
        } catch (NullPointerException e) {
            System.out.println("containsAll(null) 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secIsEmpty() {
        section("isEmpty-true-false");
        SimpleList<String> list = new SimpleList<String>();
        System.out.println("新建 isEmpty: " + list.isEmpty());
        list.add("甲");
        System.out.println("加一个后 isEmpty: " + list.isEmpty());
        list.clear();
        System.out.println("清空后 isEmpty: " + list.isEmpty());
    }

    static void secIteratorBasic() {
        section("iterator-basic");
        SimpleList<String> list = new SimpleList<String>();
        list.addAll(Arrays.asList("甲", "乙", "丙"));
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            System.out.println("next: " + it.next());
        }
        for (String s : list) {
            System.out.println("for-each: " + s);
        }
    }

    static void secIteratorEmpty() {
        section("iterator-empty");
        Iterator<String> empty = new ReadOnly<String>(new ArrayList<String>()).iterator();
        System.out.println("空集合 hasNext: " + empty.hasNext());
    }

    static void secIteratorRemove() {
        section("iterator-remove");
        ReadOnly<String> readOnly = new ReadOnly<String>(Arrays.asList("甲", "乙"));
        Iterator<String> unsupported = readOnly.iterator();
        unsupported.next();
        try {
            unsupported.remove();
        } catch (UnsupportedOperationException e) {
            System.out.println("只读迭代器 remove 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secRemoveFirst() {
        section("remove-first");
        SimpleList<String> list = new SimpleList<String>();
        list.addAll(Arrays.asList("甲", "乙", "甲"));
        System.out.println("remove(甲) 返回: " + list.remove("甲") + "，内容: " + list);
        System.out.println("remove(丙) 返回: " + list.remove("丙") + "，内容: " + list);
    }

    static void secRemoveNull() {
        section("remove-null");
        SimpleList<String> list = new SimpleList<String>();
        list.addAll(Arrays.asList("甲", null, "乙"));
        System.out.println("remove(null) 返回: " + list.remove(null) + "，内容: " + list);
        System.out.println("再 remove(null) 返回: " + list.remove(null));
    }

    static void secRemoveReadonly() {
        section("remove-readonly");
        List<String> backing = new ArrayList<String>(Arrays.asList("甲", "乙"));
        ReadOnly<String> readOnly = new ReadOnly<String>(backing);
        System.out.println("不存在的元素 remove 返回: " + readOnly.remove("丙"));
        try {
            readOnly.remove("甲");
        } catch (UnsupportedOperationException e) {
            System.out.println("存在的元素 remove 抛: " + e.getClass().getSimpleName());
        }
        System.out.println("底层列表未被改动: " + backing);
    }

    static void secRemoveAllModified() {
        section("removeAll-modified");
        SimpleList<String> list = new SimpleList<String>();
        list.addAll(Arrays.asList("甲", "乙", "丙", "丁"));
        System.out.println("removeAll([乙, 丁]) 返回: " + list.removeAll(Arrays.asList("乙", "丁")) + "，内容: " + list);
        System.out.println("没有交集时返回: " + list.removeAll(Arrays.asList("戊")) + "，内容: " + list);
        System.out.println("参数为空集合时返回: " + list.removeAll(Collections.<String>emptyList()));
    }

    static void secRemoveAllNpe() {
        section("removeAll-npe");
        SimpleList<String> list = new SimpleList<String>();
        try {
            list.removeAll(null);
        } catch (NullPointerException e) {
            System.out.println("removeAll(null) 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secRemoveAllReadonly() {
        section("removeAll-readonly");
        ReadOnly<String> readOnly = new ReadOnly<String>(Arrays.asList("甲", "乙"));
        System.out.println("没有交集时返回: " + readOnly.removeAll(Arrays.asList("丙")));
        try {
            readOnly.removeAll(Arrays.asList("甲"));
        } catch (UnsupportedOperationException e) {
            System.out.println("有交集时抛: " + e.getClass().getSimpleName());
        }
    }

    static void secRetainAllModified() {
        section("retainAll-modified");
        SimpleList<String> list = new SimpleList<String>();
        list.addAll(Arrays.asList("甲", "乙", "丙"));
        System.out.println("retainAll([甲, 丙]) 返回: " + list.retainAll(Arrays.asList("甲", "丙")) + "，内容: " + list);
        System.out.println("再删一次返回: " + list.retainAll(Arrays.asList("甲", "丙")) + "，内容: " + list);
        System.out.println("保留空集合返回: " + list.retainAll(Collections.<String>emptyList()) + "，内容: " + list);
    }

    static void secRetainAllNpe() {
        section("retainAll-npe");
        SimpleList<String> list = new SimpleList<String>();
        try {
            list.retainAll(null);
        } catch (NullPointerException e) {
            System.out.println("retainAll(null) 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secRetainAllReadonly() {
        section("retainAll-readonly");
        ReadOnly<String> readOnly = new ReadOnly<String>(Arrays.asList("甲", "乙"));
        System.out.println("全部保留时返回: " + readOnly.retainAll(Arrays.asList("甲", "乙")));
        try {
            readOnly.retainAll(Arrays.asList("甲"));
        } catch (UnsupportedOperationException e) {
            System.out.println("需要删除时抛: " + e.getClass().getSimpleName());
        }
    }

    static void secSize() {
        section("size-basic");
        System.out.println("空集合 size: " + new SimpleList<String>().size());
        SimpleList<String> list = new SimpleList<String>();
        list.add("甲");
        list.add("乙");
        list.add("丙");
        System.out.println("加三个后 size: " + list.size());
        System.out.println("只读集合 size: " + new ReadOnly<String>(Arrays.asList("甲", "乙")).size());
    }

    static void secToArrayBasic() {
        section("toArray-basic");
        SimpleList<String> list = new SimpleList<String>();
        list.addAll(Arrays.asList("甲", "乙", "丙"));
        Object[] array = list.toArray();
        System.out.println("长度: " + array.length + "，内容: " + Arrays.toString(array));
        array[0] = "改";
        System.out.println("改返回的数组不影响集合: " + list);
        System.out.println("每次调用都是新数组: " + (list.toArray() == list.toArray()));
    }

    static void secToArrayHint() {
        section("toArray-hint");
        HintSize<String> lying = new HintSize<String>(Arrays.asList("甲", "乙", "丙"));
        System.out.println("size() 只报 " + lying.size() + "，toArray() 长度却是 " + lying.toArray().length);
        String[] one = new String[1];
        String[] result = lying.toArray(one);
        System.out.println("传入长度 1 的数组，得到新数组: " + (result != one) + "，内容: " + Arrays.toString(result));
    }

    static void secToArrayTyped() {
        section("toArray-typed");
        SimpleList<String> list = new SimpleList<String>();
        list.addAll(Arrays.asList("甲", "乙"));
        String[] fresh = list.toArray(new String[0]);
        System.out.println("new String[0]: 长度 " + fresh.length + "，内容 " + Arrays.toString(fresh));
        String[] exact = new String[2];
        System.out.println("长度刚好时返回原数组: " + (list.toArray(exact) == exact) + "，内容: " + Arrays.toString(exact));
        String[] roomy = new String[4];
        Arrays.fill(roomy, "占位");
        String[] same = list.toArray(roomy);
        System.out.println("长度富余时返回原数组: " + (same == roomy) + "，内容: " + Arrays.toString(same));
    }

    static void secToArrayTypedErrors() {
        section("toArray-typed-errors");
        SimpleList<Integer> numbers = new SimpleList<Integer>();
        numbers.add(1);
        try {
            numbers.toArray(new String[0]);
        } catch (ArrayStoreException e) {
            System.out.println("元素类型不匹配抛: " + e.getClass().getSimpleName());
        }
        try {
            numbers.toArray((String[]) null);
        } catch (NullPointerException e) {
            System.out.println("数组为 null 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secToStringEmpty() {
        section("toString-empty");
        AbstractCollection<String> empty = new SimpleList<String>();
        System.out.println("空集合: " + empty.toString());
        AbstractCollection<String> readOnlyEmpty = new ReadOnly<String>(new ArrayList<String>());
        System.out.println("只读空集合: " + readOnlyEmpty.toString());
    }

    static void secToStringElements() {
        section("toString-elements");
        AbstractCollection<String> list = new SimpleList<String>();
        list.addAll(Arrays.asList("甲", "乙", "丙"));
        System.out.println("三个元素: " + list.toString());
        AbstractCollection<Object> withNull = new SimpleList<Object>();
        withNull.add("甲");
        withNull.add(null);
        System.out.println("含 null 元素: " + withNull.toString());
    }

    static void secToStringSelf() {
        section("toString-self");
        AbstractCollection<Object> self = new SimpleList<Object>();
        self.add("甲");
        self.add(self);
        System.out.println("集合包含自己: " + self.toString());
    }

    public static void main(String[] args) {
        secConstructor();
        secAddUnsupported();
        secAddSupported();
        secAddAllModified();
        secAddAllPartial();
        secAddAllReadonly();
        secClearModifiable();
        secClearReadonly();
        secContainsBasic();
        secContainsNull();
        secContainsAllTrue();
        secContainsAllNpe();
        secIsEmpty();
        secIteratorBasic();
        secIteratorEmpty();
        secIteratorRemove();
        secRemoveFirst();
        secRemoveNull();
        secRemoveReadonly();
        secRemoveAllModified();
        secRemoveAllNpe();
        secRemoveAllReadonly();
        secRetainAllModified();
        secRetainAllNpe();
        secRetainAllReadonly();
        secSize();
        secToArrayBasic();
        secToArrayHint();
        secToArrayTyped();
        secToArrayTypedErrors();
        secToStringEmpty();
        secToStringElements();
        secToStringSelf();
    }
}
