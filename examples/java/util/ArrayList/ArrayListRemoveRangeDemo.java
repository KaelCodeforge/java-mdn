import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

/**
 * ArrayList.removeRange 示例：这是受保护方法，通过子类暴露后演示。
 */
public class ArrayListRemoveRangeDemo {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class RemovableList<E> extends ArrayList<E> {
        RemovableList(Collection<E> c) {
            super(c);
        }

        void dropRange(int fromIndex, int toIndex) {
            removeRange(fromIndex, toIndex);
        }
    }

    public static void main(String[] args) {
        section("removeRange-basic");
        RemovableList<String> list = new RemovableList<String>(Arrays.asList("a", "b", "c", "d", "e"));
        System.out.println("删除前 -> " + list);
        list.dropRange(1, 3);
        System.out.println("removeRange(1, 3) 后 -> " + list);
        System.out.println("size() -> " + list.size());

        section("removeRange-empty-range");
        // ArrayList.removeRange 在 fromIndex == toIndex 时不删除任何元素
        RemovableList<String> same = new RemovableList<String>(Arrays.asList("a", "b", "c"));
        same.dropRange(1, 1);
        System.out.println("fromIndex == toIndex 时 -> " + same);

        section("removeRange-to-end");
        // ArrayList.removeRange 的 toIndex 可以等于 size()
        RemovableList<String> tail = new RemovableList<String>(Arrays.asList("a", "b", "c", "d"));
        tail.dropRange(2, 4);
        System.out.println("removeRange(2, 4) 后 -> " + tail);

        section("removeRange-out-of-range");
        // ArrayList.removeRange 的 toIndex 超过 size() 时抛出 IndexOutOfBoundsException
        RemovableList<String> bad = new RemovableList<String>(Arrays.asList("a", "b", "c"));
        try {
            bad.dropRange(0, 5);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("toIndex 大于 size() 抛出 IndexOutOfBoundsException 的子类 -> "
                    + (e instanceof IndexOutOfBoundsException));
        }
    }
}
