import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

// Comparable：让一个类「自带」自然顺序
public class ComparableBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {

        // ---- 三步：声明 implements、实现 compareTo、返回负/零/正 ----
        section("declare");
        class Version implements Comparable<Version> {
            final int major;
            final int minor;

            Version(int major, int minor) {
                this.major = major;
                this.minor = minor;
            }

            @Override
            public int compareTo(Version other) {
                int c = Integer.compare(this.major, other.major);
                return c != 0 ? c : Integer.compare(this.minor, other.minor);
            }

            @Override
            public String toString() {
                return major + "." + minor;
            }
        }
        Version v110 = new Version(1, 10);
        Version v12 = new Version(1, 2);
        System.out.println("1.10.compareTo(1.2) = " + v110.compareTo(v12) + "（正数，说明 1.10 更大）");
        System.out.println("1.2.compareTo(1.10) = " + v12.compareTo(v110) + "（负数）");
        System.out.println("相等时 = " + new Version(1, 2).compareTo(new Version(1, 2)));

        // ---- 返回值只保证符号，不保证是 -1 / 0 / 1 ----
        section("three-way");
        System.out.println("看符号：" + Integer.signum(v110.compareTo(v12))
                + " / " + Integer.signum(v12.compareTo(v110))
                + " / " + Integer.signum(v12.compareTo(new Version(1, 2))));
        System.out.println("\"z\".compareTo(\"a\") = " + "z".compareTo("a") + "（不是 1，是码点差 25）");

        // ---- 数组排序 ----
        section("sort-array");
        Version[] arr = {new Version(1, 10), new Version(1, 2), new Version(2, 0), new Version(0, 9)};
        Arrays.sort(arr);
        System.out.println("Arrays.sort 之后：" + Arrays.toString(arr));

        // ---- 集合排序 ----
        section("sort-list");
        List<Version> list = new ArrayList<>(Arrays.asList(new Version(2, 0), new Version(1, 10), new Version(1, 2)));
        Collections.sort(list);
        System.out.println("Collections.sort 之后：" + list);

        // ---- TreeSet：compareTo 返回 0 就算重复 ----
        section("tree-set");
        Set<Version> set = new TreeSet<>(Arrays.asList(new Version(1, 2), new Version(1, 2), new Version(1, 10)));
        System.out.println("传入 3 个（两个相等），TreeSet 里剩 " + set.size() + " 个：" + set);

        // ---- compareTo 与 equals 不一致的后果 ----
        section("equals-mismatch");
        class ByName implements Comparable<ByName> {
            final String name;

            ByName(String name) {
                this.name = name;
            }

            @Override
            public int compareTo(ByName o) {
                return name.compareTo(o.name);
            }

            @Override
            public String toString() {
                return name;
            }
        }
        ByName a1 = new ByName("amy");
        ByName a2 = new ByName("amy");
        Set<ByName> treeSet = new TreeSet<>();
        treeSet.add(a1);
        treeSet.add(a2);
        System.out.println("equals 认为相等：" + a1.equals(a2) + "，而 TreeSet 里只剩 " + treeSet.size() + " 个");
        System.out.println("同一个对象放进 HashSet：" + new HashSet<>(Arrays.asList(a1, a2)).size() + " 个（HashSet 看 hashCode/equals）");

        // ---- 不想改类？用 Comparator 换顺序 ----
        section("comparator-override");
        List<Version> mixed = new ArrayList<>(Arrays.asList(new Version(1, 2), new Version(2, 0), new Version(1, 10)));
        Collections.sort(mixed, Comparator.reverseOrder());
        System.out.println("倒序：" + mixed);
        Collections.sort(mixed, (x, y) -> Integer.compare(x.minor, y.minor));
        System.out.println("只按 minor 排：" + mixed);

        // ---- TreeMap 的 key 必须是 Comparable（或者给 TreeMap 传 Comparator）----
        section("tree-map-key");
        Map<Object, String> map = new TreeMap<>();
        map.put("a", "first");
        try {
            map.put(new Object(), "second");
            System.out.println("没抛异常");
        } catch (ClassCastException e) {
            System.out.println("非 Comparable 的 key：第二次 put 时抛 ClassCastException");
        }

        // ---- 传 null 的约定 ----
        section("null-npe");
        try {
            v12.compareTo(null);
            System.out.println("没抛异常");
        } catch (NullPointerException e) {
            System.out.println("compareTo(null) 抛 NullPointerException");
        }

        // ---- 直接调用 compareTo 看返回值 ----
        section("compareto");
        System.out.println("\"apple\".compareTo(\"fig\") = " + "apple".compareTo("fig") + "（码点差，负数表示在前）");
        System.out.println("\"fig\".compareTo(\"apple\") = " + "fig".compareTo("apple"));
        String[] words = {"pear", "apple", "fig"};
        Arrays.sort(words);
        System.out.println("Arrays.sort 就是反复调它：" + Arrays.toString(words));
    }
}
