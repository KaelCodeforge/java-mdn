import java.util.Enumeration;
import java.util.NoSuchElementException;
import java.util.Vector;

/** Enumeration 的成员示例：接口用法、hasMoreElements 与 nextElement */
public class EnumerationBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("Enumeration-class");
        Vector<String> v = new Vector<String>();
        v.add("alpha");
        v.add("beta");
        v.add("gamma");
        Enumeration<String> e = v.elements();
        while (e.hasMoreElements()) {
            System.out.println("元素: " + e.nextElement());
        }

        section("hasMoreElements-basic");
        Vector<String> items = new Vector<String>();
        items.add("first");
        items.add("second");
        Enumeration<String> it = items.elements();
        System.out.println("刚取得时有更多元素: " + it.hasMoreElements());
        it.nextElement();
        System.out.println("取走一个后仍有: " + it.hasMoreElements());
        it.nextElement();
        System.out.println("全部取完后: " + it.hasMoreElements());
        Vector<String> empty = new Vector<String>();
        System.out.println("空 Vector 一开始就是 false: " + empty.elements().hasMoreElements());

        section("nextElement-basic");
        Vector<Integer> nums = new Vector<Integer>();
        nums.add(10);
        nums.add(20);
        Enumeration<Integer> en = nums.elements();
        System.out.println("第一个: " + en.nextElement());
        System.out.println("第二个: " + en.nextElement());
        System.out.println("还有元素吗: " + en.hasMoreElements());
        try {
            en.nextElement();
        } catch (NoSuchElementException ex) {
            System.out.println("没有更多元素时抛: " + ex.getClass().getName());
            System.out.println("消息: " + ex.getMessage());
        }
    }
}
