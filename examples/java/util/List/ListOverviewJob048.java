import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * List 接口类页的总览示例：有序、可重复、按下标访问，
 * 以及不同实现之间 equals/hashCode 的一致性。
 */
public class ListOverviewJob048 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("list-basics");
        List<String> list = new ArrayList<String>();
        list.add("b");
        list.add("a");
        list.add("c");
        System.out.println("依次 add 3 个元素 -> " + list);
        System.out.println("get(1) 按下标取 -> " + list.get(1));
        list.add(1, "x");
        System.out.println("add(1, \"x\") 插入下标 1 -> " + list);
        list.remove("a");
        System.out.println("remove(\"a\") 删掉第一个 a -> " + list + "，size -> " + list.size());

        section("list-duplicates");
        List<String> dup = new ArrayList<String>();
        dup.add("a");
        dup.add("a");
        dup.add("a");
        System.out.println("允许重复元素 -> " + dup + "，size -> " + dup.size());

        section("list-comparison");
        List<String> arrayList = new ArrayList<String>();
        arrayList.add("a");
        arrayList.add("b");
        List<String> linkedList = new LinkedList<String>();
        linkedList.add("a");
        linkedList.add("b");
        System.out.println("ArrayList.equals(LinkedList) 同序 -> " + arrayList.equals(linkedList));
        System.out.println("两者 hashCode 相等 -> " + (arrayList.hashCode() == linkedList.hashCode()));

        section("list-indexed-loop");
        List<String> words = new ArrayList<String>();
        words.add("one");
        words.add("two");
        words.add("three");
        StringBuilder joined = new StringBuilder();
        for (int i = 0; i < words.size(); i++) {
            if (i > 0) {
                joined.append(",");
            }
            joined.append(words.get(i));
        }
        System.out.println("按下标遍历 -> " + joined);
    }
}
