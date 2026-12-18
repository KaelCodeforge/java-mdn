import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.RandomAccess;

/**
 * RandomAccess 类页示例：用 instanceof 判断列表是否支持快速随机访问并选择遍历策略。
 */
public class RandomAccessBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 按列表是否实现 RandomAccess 选择下标循环或迭代器循环 */
    static long sum(List<Integer> list) {
        long total = 0;
        if (list instanceof RandomAccess) {
            for (int i = 0, n = list.size(); i < n; i++) {
                total += list.get(i);
            }
            return total + 0;
        }
        for (Integer value : list) {
            total += value;
        }
        return total;
    }

    /** 自定义的数组支撑列表：下标访问是常数时间，因此声明实现 RandomAccess */
    static class ArrayBackedList extends AbstractList<String> implements RandomAccess {
        private final String[] items;

        ArrayBackedList(String... items) {
            this.items = items;
        }

        public String get(int index) {
            return items[index];
        }

        public int size() {
            return items.length;
        }
    }

    public static void main(String[] args) {
        section("RandomAccess-class");
        System.out.println("RandomAccess 是接口 -> " + RandomAccess.class.isInterface());
        System.out.println("自身声明的方法数 -> " + RandomAccess.class.getDeclaredMethods().length);

        section("RandomAccess-arraylist");
        List<Integer> arrayList = new ArrayList<Integer>(Arrays.asList(1, 2, 3, 4));
        System.out.println("ArrayList 实现 RandomAccess -> " + (arrayList instanceof RandomAccess));

        section("RandomAccess-linkedlist");
        List<Integer> linkedList = new LinkedList<Integer>(Arrays.asList(1, 2, 3, 4));
        System.out.println("LinkedList 实现 RandomAccess -> " + (linkedList instanceof RandomAccess));

        section("RandomAccess-strategy");
        System.out.println("ArrayList 求和 -> " + sum(arrayList));
        System.out.println("LinkedList 求和 -> " + sum(linkedList));

        section("RandomAccess-wrappers");
        System.out.println("Arrays.asList 实现 RandomAccess -> "
                + (Arrays.asList("a", "b") instanceof RandomAccess));
        System.out.println("Collections.singletonList 实现 RandomAccess -> "
                + (Collections.singletonList("a") instanceof RandomAccess));
        System.out.println("Collections.emptyList 实现 RandomAccess -> "
                + (Collections.emptyList() instanceof RandomAccess));
        System.out.println("ArrayList 的不可变包装实现 RandomAccess -> "
                + (Collections.unmodifiableList(arrayList) instanceof RandomAccess));
        System.out.println("LinkedList 的不可变包装实现 RandomAccess -> "
                + (Collections.unmodifiableList(linkedList) instanceof RandomAccess));

        section("RandomAccess-custom-list");
        List<String> custom = new ArrayBackedList("x", "y", "z");
        System.out.println("自定义列表实现 RandomAccess -> " + (custom instanceof RandomAccess));
        System.out.println("下标访问 get(1) -> " + custom.get(1));
        System.out.println("大小 -> " + custom.size());
    }
}
