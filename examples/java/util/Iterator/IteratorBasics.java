import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/** Iterator 的成员示例：hasNext、next、remove 与 forEachRemaining */
public class IteratorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-demo");
        List<String> langs = Arrays.asList("Java", "Kotlin", "Scala");
        for (Iterator<String> it = langs.iterator(); it.hasNext();) {
            System.out.println("元素: " + it.next());
        }

        section("has-next");
        Iterator<String> it = Arrays.asList("a", "b").iterator();
        System.out.println("刚拿到时: " + it.hasNext());
        it.next();
        System.out.println("取过一个后: " + it.hasNext());
        it.next();
        System.out.println("全部取完: " + it.hasNext());

        section("next");
        Iterator<String> one = Arrays.asList("only").iterator();
        System.out.println("未取时: " + one.next());
        try {
            one.next();
        } catch (NoSuchElementException e) {
            System.out.println("没了再取: " + e.getClass().getSimpleName());
        }

        section("remove");
        List<String> numbers = new ArrayList<String>(Arrays.asList("1", "2", "3", "4"));
        for (Iterator<String> i = numbers.iterator(); i.hasNext();) {
            if (Integer.parseInt(i.next()) % 2 == 0) {
                i.remove();
            }
        }
        System.out.println("删掉偶数后: " + numbers);
        Iterator<String> fresh = new ArrayList<String>(Arrays.asList("x")).iterator();
        try {
            fresh.remove();
        } catch (IllegalStateException e) {
            System.out.println("还没 next 就 remove: " + e.getClass().getSimpleName());
        }
        Iterator<String> twice = new ArrayList<String>(Arrays.asList("x", "y")).iterator();
        twice.next();
        twice.remove();
        try {
            twice.remove();
        } catch (IllegalStateException e) {
            System.out.println("对同一个元素 remove 两次: " + e.getClass().getSimpleName());
        }
        Iterator<String> fixed = Arrays.asList("u", "v").iterator();
        fixed.next();
        try {
            fixed.remove();
        } catch (UnsupportedOperationException e) {
            System.out.println("不支持删除的迭代器: " + e.getClass().getSimpleName());
        }

        section("forEach-remaining");
        Iterator<String> remaining = Arrays.asList("a", "b", "c", "d").iterator();
        System.out.println("先手动取一个: " + remaining.next());
        final StringBuilder seen = new StringBuilder();
        remaining.forEachRemaining(s -> seen.append(s));
        System.out.println("剩下依次交给 action: " + seen);
        Iterator<String> exhausted = Arrays.asList("x").iterator();
        exhausted.next();
        final int[] calls = {0};
        exhausted.forEachRemaining(s -> calls[0]++);
        System.out.println("已耗尽后再调用执行次数: " + calls[0]);
        try {
            remaining.forEachRemaining(null);
        } catch (NullPointerException e) {
            System.out.println("action 为 null: " + e.getClass().getSimpleName());
        }
    }
}
