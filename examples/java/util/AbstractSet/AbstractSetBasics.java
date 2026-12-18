import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/** AbstractSet 的成员示例：子类化骨架实现，以及 equals / hashCode / removeAll 的行为 */
public class AbstractSetBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 只实现 iterator / size / add，其余方法全部继承自 AbstractSet 与 AbstractCollection */
    static class ArraySet<E> extends AbstractSet<E> {
        private final List<E> elements = new ArrayList<E>();

        @Override
        public Iterator<E> iterator() {
            return elements.iterator();
        }

        @Override
        public int size() {
            return elements.size();
        }

        @Override
        public boolean add(E element) {
            if (elements.contains(element)) {
                return false;
            }
            return elements.add(element);
        }
    }

    /** 显式调用父类构造器的子类 */
    static class TracedSet extends ArraySet<String> {
        TracedSet() {
            super();
        }
    }

    /** 迭代器不支持 remove 的只读集合 */
    static class ReadOnlySet<E> extends AbstractSet<E> {
        private final List<E> elements;

        ReadOnlySet(List<E> elements) {
            this.elements = elements;
        }

        @Override
        public Iterator<E> iterator() {
            final Iterator<E> delegate = elements.iterator();
            return new Iterator<E>() {
                public boolean hasNext() {
                    return delegate.hasNext();
                }

                public E next() {
                    return delegate.next();
                }

                public void remove() {
                    throw new UnsupportedOperationException("只读集合不支持删除");
                }
            };
        }

        @Override
        public int size() {
            return elements.size();
        }
    }

    static <E> ArraySet<E> setOf(List<E> items) {
        ArraySet<E> set = new ArraySet<E>();
        for (E item : items) {
            set.add(item);
        }
        return set;
    }

    public static void main(String[] args) {
        section("AbstractSet-class");
        ArraySet<String> classEmpty = new ArraySet<String>();
        System.out.println("空集合: " + classEmpty + "，isEmpty=" + classEmpty.isEmpty());
        ArraySet<String> colors = setOf(Arrays.asList("red", "green", "blue"));
        System.out.println("加入三个元素: " + colors + "，size=" + colors.size());
        System.out.println("重复 add 同一个元素返回: " + colors.add("green") + "，size 仍为: " + colors.size());
        System.out.println("contains red: " + colors.contains("red") + "，remove red: " + colors.remove("red") + "，剩余: " + colors);
        HashSet<String> another = new HashSet<String>(Arrays.asList("blue", "green"));
        System.out.println("与另一个 Set 实现 equals: " + colors.equals(another) + "，hashCode 相同: " + (colors.hashCode() == another.hashCode()));

        section("AbstractSet-ctor");
        ArraySet<String> ctorSet = new ArraySet<String>();
        ctorSet.add("alpha");
        ctorSet.add("beta");
        System.out.println("子类构造器隐式调用 super() 后可用: " + ctorSet + "，size=" + ctorSet.size());
        TracedSet traced = new TracedSet();
        traced.add("x");
        System.out.println("显式调用 super() 的子类: " + traced + "，是否 AbstractSet 实例: " + (traced instanceof AbstractSet));

        section("equals-same-and-different-impl");
        ArraySet<String> eqCustom = setOf(Arrays.asList("x", "y"));
        HashSet<String> eqHashSet = new HashSet<String>(Arrays.asList("y", "x"));
        System.out.println("ArraySet 与 HashSet 元素相同: " + eqCustom.equals(eqHashSet));
        System.out.println("反向 HashSet.equals(ArraySet): " + eqHashSet.equals(eqCustom));
        System.out.println("同一个对象: " + eqCustom.equals(eqCustom));
        System.out.println("大小相同但元素不同: " + eqCustom.equals(new HashSet<String>(Arrays.asList("x", "z"))));
        System.out.println("大小不同: " + eqCustom.equals(Collections.singleton("x")));
        System.out.println("不是 Set（List）: " + eqCustom.equals(Arrays.asList("x", "y")));
        System.out.println("参数为 null: " + eqCustom.equals(null));

        section("hashCode-sum");
        ArraySet<String> hcCustom = setOf(Arrays.asList("a", "b"));
        HashSet<String> hcHashSet = new HashSet<String>(Arrays.asList("b", "a"));
        System.out.println("ArraySet hashCode: " + hcCustom.hashCode());
        System.out.println("HashSet hashCode: " + hcHashSet.hashCode());
        System.out.println("两个集合 equals: " + hcCustom.equals(hcHashSet));
        ArraySet<String> hcReversed = setOf(Arrays.asList("b", "a"));
        System.out.println("加入顺序不同 hashCode 相同: " + (hcCustom.hashCode() == hcReversed.hashCode()));
        ArraySet<String> hcEmpty = new ArraySet<String>();
        System.out.println("空集合 hashCode: " + hcEmpty.hashCode());
        ArraySet<String> hcWithNull = setOf(Arrays.asList("a", null));
        System.out.println("含 null 元素 hashCode（null 记 0）: " + hcWithNull.hashCode());

        section("removeAll-basic");
        ArraySet<String> raSet = setOf(Arrays.asList("a", "b", "c", "d"));
        boolean first = raSet.removeAll(Arrays.asList("b", "d"));
        System.out.println("第一次 removeAll 返回: " + first + "，剩余: " + raSet);
        boolean second = raSet.removeAll(Arrays.asList("b", "d"));
        System.out.println("再次 removeAll 同一集合返回: " + second + "，剩余: " + raSet);
        ArraySet<String> raOther = setOf(Arrays.asList("c", "z"));
        System.out.println("与集合 " + raOther + " 做差集前: " + raSet);
        boolean third = raSet.removeAll(raOther);
        System.out.println("removeAll(集合) 返回: " + third + "，剩余: " + raSet);

        section("removeAll-null");
        ArraySet<String> nullSet = setOf(Arrays.asList("a", "b"));
        try {
            nullSet.removeAll(null);
        } catch (NullPointerException e) {
            System.out.println("collection 为 null 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }

        section("removeAll-unsupported");
        ReadOnlySet<String> readOnly = new ReadOnlySet<String>(Arrays.asList("a", "b"));
        try {
            readOnly.removeAll(Arrays.asList("a", "b", "c", "d"));
        } catch (UnsupportedOperationException e) {
            System.out.println("本集合较小、走迭代器 remove 时抛: " + e.getClass().getSimpleName() + "，" + e.getMessage());
        }
        try {
            readOnly.removeAll(Collections.singleton("a"));
        } catch (UnsupportedOperationException e) {
            System.out.println("指定集合较小、走 remove(Object) 时抛: " + e.getClass().getSimpleName() + "，" + e.getMessage());
        }
    }
}
