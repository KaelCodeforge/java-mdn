import java.util.ArrayList;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Enumeration;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Vector;

/** Vector 的一组成员：构造、增删查、容量、protected 字段、遍历与克隆。 */
public class VectorJob017 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class MyVector<E> extends Vector<E> {
        MyVector() {
            super();
        }

        MyVector(int initialCapacity) {
            super(initialCapacity);
        }

        MyVector(int initialCapacity, int capacityIncrement) {
            super(initialCapacity, capacityIncrement);
        }

        MyVector(java.util.Collection<? extends E> c) {
            super(c);
        }

        int protectedElementCount() {
            return elementCount;
        }

        int protectedCapacityIncrement() {
            return capacityIncrement;
        }

        Object[] protectedElementData() {
            return elementData;
        }
    }

    public static void main(String[] args) {
        section("class-overview");
        Vector<String> v = new Vector<String>();
        v.add("甲");
        v.add("乙");
        System.out.println("Vector 是可增长的数组: " + v + "，size=" + v.size());
        System.out.println("按下标访问: v.get(1)=" + v.get(1));
        Vector<String> classCopy = new Vector<String>(v);
        classCopy.add("丙");
        System.out.println("复制一份再改，互不影响: " + classCopy + " / " + v);

        section("constructors-default");
        MyVector<String> ctorEmpty = new MyVector<String>();
        System.out.println("无参: size=" + ctorEmpty.size() + "，capacity=" + ctorEmpty.capacity());
        System.out.println("capacityIncrement=" + ctorEmpty.protectedCapacityIncrement()
                + "，elementCount=" + ctorEmpty.protectedElementCount());
        MyVector<String> one = new MyVector<String>(3);
        System.out.println("new Vector(3): size=" + one.size() + "，capacity=" + one.capacity());
        MyVector<String> two = new MyVector<String>(3, 5);
        System.out.println("new Vector(3, 5): capacity=" + two.capacity()
                + "，capacityIncrement=" + two.protectedCapacityIncrement());

        section("constructors-from-collection");
        List<String> src = Arrays.asList("甲", "乙", "丙");
        MyVector<String> copied = new MyVector<String>(src);
        System.out.println("从集合构造: " + copied + "，size=" + copied.size());
        copied.add("丁");
        System.out.println("副本可修改: " + copied + "，来源不变: " + src);

        section("constructors-errors");
        try {
            new Vector<String>(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("负数容量: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        try {
            new Vector<String>((List<String>) null);
        } catch (NullPointerException e) {
            System.out.println("集合为 null: " + e.getClass().getSimpleName());
        }

        section("add-append");
        Vector<String> list = new Vector<String>();
        System.out.println("add(结尾) 返回: " + list.add("甲"));
        list.add("乙");
        System.out.println("内容: " + list);

        section("add-at");
        Vector<String> at = new Vector<String>(Arrays.asList("甲", "乙", "丙"));
        at.add(1, "插队");
        System.out.println("插到下标 1: " + at);
        at.add(at.size(), "末尾");
        System.out.println("插到 size 位置: " + at);
        try {
            at.add(99, "越界");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("index > size: " + e.getClass().getSimpleName());
        }
        try {
            at.add(-1, "负数");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("index < 0: " + e.getClass().getSimpleName());
        }

        section("addAll-append");
        Vector<String> target = new Vector<String>(Arrays.asList("甲"));
        System.out.println("addAll 返回: " + target.addAll(Arrays.asList("乙", "丙")) + "，内容: " + target);
        System.out.println("addAll 空集合返回: " + target.addAll(new ArrayList<String>()));

        section("addAll-at");
        Vector<String> mixed = new Vector<String>(Arrays.asList("甲", "丁"));
        System.out.println("addAll(1, ...) 返回: " + mixed.addAll(1, Arrays.asList("乙", "丙"))
                + "，内容: " + mixed);
        try {
            mixed.addAll(99, Arrays.asList("X"));
        } catch (IndexOutOfBoundsException e) {
            System.out.println("index > size: " + e.getClass().getSimpleName());
        }
        try {
            mixed.addAll(null);
        } catch (NullPointerException e) {
            System.out.println("集合为 null: " + e.getClass().getSimpleName());
        }

        section("addElement");
        Vector<String> grow = new Vector<String>(2);
        grow.addElement("甲");
        grow.addElement("乙");
        grow.addElement("丙");
        System.out.println("addElement 三次后: " + grow + "，size=" + grow.size() + "，capacity=" + grow.capacity());

        section("capacity");
        Vector<String> cap = new Vector<String>(5);
        System.out.println("初始 capacity=" + cap.capacity() + "，size=" + cap.size());
        for (int i = 1; i <= 6; i++) {
            cap.add("项" + i);
        }
        System.out.println("加了 6 个后: size=" + cap.size() + "，capacity=" + cap.capacity());
        Vector<String> fixed = new Vector<String>(1, 3);
        for (int i = 1; i <= 4; i++) {
            fixed.add("项" + i);
        }
        System.out.println("初始 1、增量 3，放 4 个后: capacity=" + fixed.capacity());

        section("capacityIncrement");
        MyVector<String> inc = new MyVector<String>(2, 3);
        System.out.println("初始 capacityIncrement=" + inc.protectedCapacityIncrement()
                + "，capacity=" + inc.capacity());
        inc.add("甲");
        inc.add("乙");
        System.out.println("装满 2 个后: capacity=" + inc.capacity());
        inc.add("丙");
        System.out.println("溢出后: size=" + inc.size() + "，capacity=" + inc.capacity());
        MyVector<String> doubled = new MyVector<String>(2);
        doubled.add("甲");
        doubled.add("乙");
        doubled.add("丙");
        System.out.println("capacityIncrement=0 时溢出后 capacity=" + doubled.capacity());

        section("clear");
        Vector<String> cleared = new Vector<String>(Arrays.asList("甲", "乙", "丙"));
        cleared.clear();
        System.out.println("clear 后: " + cleared + "，size=" + cleared.size() + "，isEmpty=" + cleared.isEmpty());
        System.out.println("容量保留: " + cleared.capacity());
        cleared.add("新");
        System.out.println("还能继续用: " + cleared);

        section("clone");
        Vector<String> original = new Vector<String>(Arrays.asList("甲", "乙"));
        Vector<String> cloneCopy = (Vector<String>) original.clone();
        System.out.println("copy: " + cloneCopy + "，equals: " + cloneCopy.equals(original)
                + "，同一对象: " + (cloneCopy == original));
        cloneCopy.add("丙");
        cloneCopy.set(0, "改");
        System.out.println("改 clone 后 copy=" + cloneCopy + "，原 original=" + original);

        section("contains");
        Vector<String> has = new Vector<String>(Arrays.asList("甲", "乙", null));
        System.out.println("contains(\"乙\"): " + has.contains("乙"));
        System.out.println("contains(\"丙\"): " + has.contains("丙"));
        System.out.println("contains(null): " + has.contains(null));
        Vector<String> containsEmpty = new Vector<String>();
        System.out.println("空里找 null: " + containsEmpty.contains(null));

        section("containsAll");
        Vector<String> all = new Vector<String>(Arrays.asList("甲", "乙", "丙"));
        System.out.println("containsAll([甲, 丙]): " + all.containsAll(Arrays.asList("甲", "丙")));
        System.out.println("containsAll([甲, 丁]): " + all.containsAll(Arrays.asList("甲", "丁")));
        System.out.println("containsAll(空集合): " + all.containsAll(new ArrayList<String>()));
        try {
            all.containsAll(null);
        } catch (NullPointerException e) {
            System.out.println("containsAll(null): " + e.getClass().getSimpleName());
        }

        section("copyInto");
        Vector<String> source = new Vector<String>(Arrays.asList("甲", "乙"));
        String[] exact = new String[2];
        source.copyInto(exact);
        System.out.println("刚好的数组: " + Arrays.toString(exact));
        String[] roomy = new String[] {"旧", "旧", "旧"};
        source.copyInto(roomy);
        System.out.println("更大的数组（尾部不变）: " + Arrays.toString(roomy));
        try {
            source.copyInto(new String[1]);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("数组太小: " + e.getClass().getSimpleName());
        }
        try {
            source.copyInto(null);
        } catch (NullPointerException e) {
            System.out.println("数组为 null: " + e.getClass().getSimpleName());
        }
        try {
            source.copyInto(new Integer[2]);
        } catch (ArrayStoreException e) {
            System.out.println("类型不兼容: " + e.getClass().getSimpleName());
        }

        section("elementAt");
        Vector<String> elems = new Vector<String>(Arrays.asList("甲", "乙", "丙"));
        System.out.println("elementAt(0)=" + elems.elementAt(0) + "，elementAt(2)=" + elems.elementAt(2));
        try {
            elems.elementAt(3);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("index == size: " + e.getClass().getSimpleName());
        }
        try {
            elems.elementAt(-1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("index < 0: " + e.getClass().getSimpleName());
        }

        section("elementCount");
        MyVector<String> counted = new MyVector<String>(Arrays.asList("甲", "乙"));
        System.out.println("两个元素: elementCount=" + counted.protectedElementCount()
                + "，size=" + counted.size());
        counted.remove(0);
        System.out.println("删一个: elementCount=" + counted.protectedElementCount()
                + "，size=" + counted.size());
        counted.clear();
        System.out.println("clear 后: elementCount=" + counted.protectedElementCount());

        section("elementData");
        MyVector<String> backing = new MyVector<String>(5);
        backing.add("甲");
        backing.add("乙");
        Object[] data = backing.protectedElementData();
        System.out.println("elementData.length == capacity: " + (data.length == backing.capacity())
                + "（" + data.length + "）");
        System.out.println("有效部分: " + Arrays.toString(Arrays.copyOf(data, backing.protectedElementCount())));
        System.out.println("elementCount 之后是 null: " + (data[2] == null));
        backing.remove(0);
        System.out.println("remove 后被清掉的槽位: " + data[1]);

        section("elements");
        Vector<String> enumerated = new Vector<String>(Arrays.asList("甲", "乙", "丙"));
        Enumeration<String> e = enumerated.elements();
        StringBuilder order = new StringBuilder();
        while (e.hasMoreElements()) {
            order.append(e.nextElement()).append(" ");
        }
        System.out.println("按顺序取出: " + order.toString().trim());
        System.out.println("取完后 hasMoreElements: " + e.hasMoreElements());
        try {
            e.nextElement();
        } catch (NoSuchElementException ex) {
            System.out.println("取完后 nextElement: " + ex.getClass().getSimpleName());
        }

        section("ensureCapacity");
        Vector<String> ensured = new Vector<String>(2);
        System.out.println("初始 capacity=" + ensured.capacity());
        ensured.ensureCapacity(10);
        System.out.println("ensureCapacity(10) 后 capacity=" + ensured.capacity() + "，size=" + ensured.size());
        ensured.ensureCapacity(5);
        System.out.println("ensureCapacity(5) 不会缩容: " + ensured.capacity());
        Vector<String> step = new Vector<String>(2, 3);
        step.ensureCapacity(3);
        System.out.println("初始 2、增量 3，ensureCapacity(3): capacity=" + step.capacity());
        step.ensureCapacity(20);
        System.out.println("再 ensureCapacity(20): capacity=" + step.capacity());

        section("equals");
        Vector<String> a = new Vector<String>(Arrays.asList("甲", "乙"));
        Vector<String> b = new Vector<String>(Arrays.asList("甲", "乙"));
        Vector<String> c = new Vector<String>(Arrays.asList("乙", "甲"));
        List<String> equalsList = new ArrayList<String>(Arrays.asList("甲", "乙"));
        System.out.println("内容顺序相同: " + a.equals(b));
        System.out.println("顺序不同: " + a.equals(c));
        System.out.println("和 ArrayList 同内容: " + a.equals(equalsList));
        System.out.println("和 null 比: " + a.equals(null));
        System.out.println("少一个元素: " + a.equals(Arrays.asList("甲")));

        section("firstElement");
        Vector<String> first = new Vector<String>(Arrays.asList("甲", "乙"));
        System.out.println("firstElement() = " + first.firstElement());
        try {
            new Vector<String>().firstElement();
        } catch (NoSuchElementException ex) {
            System.out.println("空 vector: " + ex.getClass().getSimpleName());
        }

        section("forEach");
        Vector<String> items = new Vector<String>(Arrays.asList("甲", "乙", "丙"));
        StringBuilder sb = new StringBuilder();
        items.forEach(item -> sb.append(item).append("-"));
        System.out.println("按顺序遍历: " + sb);
        try {
            items.forEach(null);
        } catch (NullPointerException ex) {
            System.out.println("action 为 null: " + ex.getClass().getSimpleName());
        }
        try {
            items.forEach(item -> items.add(item));
        } catch (ConcurrentModificationException ex) {
            System.out.println("遍历时修改结构: " + ex.getClass().getSimpleName());
        }

        section("get");
        Vector<String> indexed = new Vector<String>(Arrays.asList("甲", "乙", "丙"));
        System.out.println("get(0)=" + indexed.get(0) + "，get(2)=" + indexed.get(2));
        try {
            indexed.get(3);
        } catch (ArrayIndexOutOfBoundsException ex) {
            System.out.println("index == size: " + ex.getClass().getSimpleName());
        }
        try {
            indexed.get(-1);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("index < 0: " + ex.getClass().getSimpleName());
        }

        section("hashCode");
        Vector<String> ha = new Vector<String>(Arrays.asList("a", "b"));
        Vector<String> hb = new Vector<String>(Arrays.asList("a", "b"));
        List<String> hlist = new ArrayList<String>(Arrays.asList("a", "b"));
        System.out.println("同内容同顺序 hashCode 相同: " + (ha.hashCode() == hb.hashCode()));
        System.out.println("和 ArrayList 同内容也相同: " + (ha.hashCode() == hlist.hashCode()));
        System.out.println("空 Vector 的 hashCode: " + new Vector<String>().hashCode());
        System.out.println("[a, b] 的 hashCode: " + ha.hashCode());

        section("indexOf");
        Vector<String> found = new Vector<String>(Arrays.asList("甲", "乙", "丙", "乙"));
        System.out.println("indexOf(\"乙\") 返回第一个: " + found.indexOf("乙"));
        System.out.println("indexOf(\"丁\") 不存在: " + found.indexOf("丁"));
        System.out.println("indexOf(null): " + found.indexOf(null));
        System.out.println("从下标 2 往后找 \"乙\": " + found.indexOf("乙", 2));
        System.out.println("从下标 4 往后找: " + found.indexOf("乙", 4));
        try {
            found.indexOf("乙", -1);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("index 为负: " + ex.getClass().getSimpleName()
                    + "（属于 IndexOutOfBoundsException: " + (ex instanceof IndexOutOfBoundsException) + "）");
        }
    }
}
