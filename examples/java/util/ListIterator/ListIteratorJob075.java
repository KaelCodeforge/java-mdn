import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/** ListIterator 的成员示例：双向遍历、游标下标与就地增删改 */
public class ListIteratorJob075 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static List<String> letters(String... items) {
        return new ArrayList<String>(Arrays.asList(items));
    }

    public static void main(String[] args) {
        section("class-overview");
        {
            List<String> list = letters("a", "b", "c");
            ListIterator<String> it = list.listIterator();
            System.out.println("初始位置: hasPrevious=" + it.hasPrevious()
                    + "，previousIndex=" + it.previousIndex()
                    + "，nextIndex=" + it.nextIndex());
            StringBuilder forward = new StringBuilder();
            while (it.hasNext()) {
                forward.append(it.next());
            }
            System.out.println("向后遍历 -> " + forward);
            System.out.println("走到末尾: nextIndex=" + it.nextIndex()
                    + "，previousIndex=" + it.previousIndex());
            StringBuilder backward = new StringBuilder();
            while (it.hasPrevious()) {
                backward.append(it.previous());
            }
            System.out.println("再向前遍历 -> " + backward);
        }

        section("add-basic");
        {
            List<String> list = letters("a", "c");
            ListIterator<String> it = list.listIterator(1);
            System.out.println("add 前 previousIndex=" + it.previousIndex()
                    + "，nextIndex=" + it.nextIndex());
            it.add("b");
            System.out.println("在 \"a\" 与 \"c\" 之间 add(\"b\") -> " + list);
            System.out.println("add 后 previousIndex=" + it.previousIndex()
                    + "，nextIndex=" + it.nextIndex());
            System.out.println("add 后 previous() -> " + it.previous());
            System.out.println("再 next() -> " + it.next() + "，继续 next() -> " + it.next());
            List<String> empty = letters();
            ListIterator<String> emptyIt = empty.listIterator();
            emptyIt.add("only");
            System.out.println("空列表 add 后 -> " + empty);
            List<String> fixed = Collections.unmodifiableList(letters("x"));
            try {
                fixed.listIterator().add("y");
            } catch (UnsupportedOperationException e) {
                System.out.println("不可修改列表 add -> " + e.getClass().getSimpleName());
            }
        }

        section("hasNext-basic");
        {
            List<String> list = letters("a", "b");
            ListIterator<String> it = list.listIterator();
            System.out.println("开始 hasNext() -> " + it.hasNext());
            it.next();
            System.out.println("读一个后 hasNext() -> " + it.hasNext());
            it.next();
            System.out.println("读完后 hasNext() -> " + it.hasNext());
            System.out.println("空列表 hasNext() -> " + letters().listIterator().hasNext());
        }

        section("hasPrevious-basic");
        {
            List<String> list = letters("a", "b");
            ListIterator<String> it = list.listIterator();
            System.out.println("开始 hasPrevious() -> " + it.hasPrevious());
            it.next();
            System.out.println("next() 一次后 hasPrevious() -> " + it.hasPrevious());
            it.previous();
            System.out.println("previous() 回来后 hasPrevious() -> " + it.hasPrevious());
        }

        section("next-basic");
        {
            List<String> list = letters("a", "b", "c");
            ListIterator<String> it = list.listIterator();
            System.out.println("next() -> " + it.next());
            System.out.println("next() -> " + it.next());
            System.out.println("previous() 后 next() -> " + it.previous() + " / " + it.next());
            it.next();
            try {
                it.next();
            } catch (NoSuchElementException e) {
                System.out.println("走到末尾再 next() -> " + e.getClass().getSimpleName());
            }
        }

        section("nextIndex-basic");
        {
            List<String> list = letters("a", "b", "c");
            ListIterator<String> it = list.listIterator();
            System.out.println("开始 nextIndex() -> " + it.nextIndex());
            it.next();
            System.out.println("next() 一次后 nextIndex() -> " + it.nextIndex());
            it.next();
            it.next();
            System.out.println("走到末尾 nextIndex() -> " + it.nextIndex()
                    + "，列表 size -> " + list.size());
            ListIterator<String> atEnd = list.listIterator(list.size());
            System.out.println("从末尾位置构造 nextIndex() -> " + atEnd.nextIndex());
        }

        section("previous-basic");
        {
            List<String> list = letters("a", "b", "c");
            ListIterator<String> it = list.listIterator(list.size());
            System.out.println("从末尾往回 previous() -> " + it.previous());
            System.out.println("再 previous() -> " + it.previous());
            System.out.println("改调 next() 返回同一元素 -> " + it.next());
            System.out.println("previous() 回到 \"b\" -> " + it.previous());
            System.out.println("再 previous() 回到 \"a\" -> " + it.previous());
            try {
                it.previous();
            } catch (NoSuchElementException e) {
                System.out.println("走到开头再 previous() -> " + e.getClass().getSimpleName());
            }
        }

        section("previousIndex-basic");
        {
            List<String> list = letters("a", "b", "c");
            ListIterator<String> it = list.listIterator();
            System.out.println("开始 previousIndex() -> " + it.previousIndex());
            it.next();
            System.out.println("next() 一次后 previousIndex() -> " + it.previousIndex());
            it.next();
            System.out.println("next() 两次后 previousIndex() -> " + it.previousIndex());
            it.previous();
            System.out.println("previous() 一次后 previousIndex() -> " + it.previousIndex());
        }

        section("remove-basic");
        {
            List<String> list = letters("a", "b", "c");
            ListIterator<String> it = list.listIterator();
            it.next();
            it.remove();
            System.out.println("next() 后 remove() -> " + list);
            it.next();
            it.previous();
            it.remove();
            System.out.println("previous() 后 remove() 删的是刚返回的元素 -> " + list);
            try {
                it.remove();
            } catch (IllegalStateException e) {
                System.out.println("连续 remove() -> " + e.getClass().getSimpleName());
            }
            ListIterator<String> fresh = letters("a").listIterator();
            try {
                fresh.remove();
            } catch (IllegalStateException e) {
                System.out.println("没调用 next/previous 就 remove() -> " + e.getClass().getSimpleName());
            }
            List<String> fixed = Collections.unmodifiableList(letters("x"));
            ListIterator<String> fixedIt = fixed.listIterator();
            fixedIt.next();
            try {
                fixedIt.remove();
            } catch (UnsupportedOperationException e) {
                System.out.println("不可修改列表 remove() -> " + e.getClass().getSimpleName());
            }
        }

        section("set-basic");
        {
            List<String> list = letters("a", "b", "c");
            ListIterator<String> it = list.listIterator();
            it.next();
            it.set("A");
            System.out.println("next() 后 set(\"A\") -> " + list);
            it.next();
            it.next();
            it.previous();
            it.set("C");
            System.out.println("previous() 后 set(\"C\") -> " + list);
            ListIterator<String> fresh = letters("a").listIterator();
            try {
                fresh.set("x");
            } catch (IllegalStateException e) {
                System.out.println("没调用 next/previous 就 set() -> " + e.getClass().getSimpleName());
            }
            ListIterator<String> afterRemove = letters("a", "b").listIterator();
            afterRemove.next();
            afterRemove.remove();
            try {
                afterRemove.set("x");
            } catch (IllegalStateException e) {
                System.out.println("remove() 后再 set() -> " + e.getClass().getSimpleName());
            }
            List<String> fixed = Collections.unmodifiableList(letters("x"));
            ListIterator<String> fixedIt = fixed.listIterator();
            fixedIt.next();
            try {
                fixedIt.set("y");
            } catch (UnsupportedOperationException e) {
                System.out.println("不可修改列表 set() -> " + e.getClass().getSimpleName());
            }
        }
    }
}
