import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/** 查找与删除：contains / indexOf / lastIndexOf / remove(index) / remove(Object) /
 *  removeAll / retainAll / removeIf / 边遍历边删的坑 */
public class Search {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("contains");
        ArrayList<String> list = new ArrayList<String>(Arrays.asList("甲", "乙", "丙"));
        System.out.println("找乙: " + list.contains("乙"));
        System.out.println("找丁: " + list.contains("丁"));
        System.out.println("找 null: " + list.contains(null));

        section("index-of");
        ArrayList<String> dup = new ArrayList<String>(Arrays.asList("a", "b", "a"));
        System.out.println("第一个 a 在下标: " + dup.indexOf("a"));
        System.out.println("找不到返回: " + dup.indexOf("z"));

        section("last-index-of");
        ArrayList<String> dup2 = new ArrayList<String>(Arrays.asList("a", "b", "a"));
        System.out.println("最后一个 a 在下标: " + dup2.lastIndexOf("a"));
        System.out.println("找不到返回: " + dup2.lastIndexOf("z"));

        section("remove-index");
        ArrayList<String> nums = new ArrayList<String>(Arrays.asList("x", "y", "z"));
        String removed = nums.remove(1);
        System.out.println("删掉的元素: " + removed);
        System.out.println("剩下: " + nums);

        section("remove-object");
        ArrayList<String> words = new ArrayList<String>(Arrays.asList("x", "y", "x"));
        System.out.println("删第一个 x 成功: " + words.remove("x"));
        System.out.println("只剩一个 x: " + words);
        System.out.println("再删不存在的 q: " + words.remove("q"));

        section("remove-all");
        ArrayList<String> all = new ArrayList<String>(Arrays.asList("a", "b", "c", "b"));
        all.removeAll(Arrays.asList("b", "c"));
        System.out.println("批量删掉 b 和 c: " + all);

        section("retain-all");
        ArrayList<String> keep = new ArrayList<String>(Arrays.asList("a", "b", "c", "b"));
        keep.retainAll(Arrays.asList("b", "c"));
        System.out.println("只留下 b 和 c: " + keep);

        section("remove-if");
        ArrayList<Integer> ints = new ArrayList<Integer>(Arrays.asList(1, 2, 3, 4, 5, 6));
        ints.removeIf(n -> n % 2 == 0);
        System.out.println("删掉所有偶数: " + ints);

        section("remove-while-iterating");
        ArrayList<String> unsafe = new ArrayList<String>(Arrays.asList("a", "b", "c"));
        try {
            for (String s : unsafe) {
                if ("a".equals(s)) {
                    unsafe.remove(s);
                }
            }
        } catch (RuntimeException e) {
            System.out.println("边遍历边 remove 直接抛: " + e.getClass().getSimpleName());
        }
        Iterator<String> safe = unsafe.iterator();
        while (safe.hasNext()) {
            if ("a".equals(safe.next())) {
                safe.remove();
            }
        }
        System.out.println("改用 iterator().remove() 才安全: " + unsafe);
    }
}
