import java.math.BigDecimal;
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

        section("three-way");
        System.out.println("看符号：" + Integer.signum(v110.compareTo(v12))
                + " / " + Integer.signum(v12.compareTo(v110))
                + " / " + Integer.signum(v12.compareTo(new Version(1, 2))));
        System.out.println("\"z\".compareTo(\"a\") = " + "z".compareTo("a") + "（不是 1，是码点差 25）");

        section("sort-array");
        Version[] arr = {new Version(1, 10), new Version(1, 2), new Version(2, 0), new Version(0, 9)};
        Arrays.sort(arr);
        System.out.println("Arrays.sort 之后：" + Arrays.toString(arr));

        section("sort-list");
        List<Version> list = new ArrayList<>(Arrays.asList(new Version(2, 0), new Version(1, 10), new Version(1, 2)));
        Collections.sort(list);
        System.out.println("Collections.sort 之后：" + list);

        section("tree-set");
        Set<Version> set = new TreeSet<>(Arrays.asList(new Version(1, 2), new Version(1, 2), new Version(1, 10)));
        System.out.println("传入 3 个（两个相等），TreeSet 里剩 " + set.size() + " 个：" + set);

        section("equals-mismatch");
        class ByName implements Comparable<ByName> {
            final String name;

            ByName(String name) {
                this.name = name;
            }

            @Override
            public int compareTo(ByName other) {
                return name.compareTo(other.name);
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

        section("comparator-override");
        List<Version> mixed = new ArrayList<>(Arrays.asList(new Version(1, 2), new Version(2, 0), new Version(1, 10)));
        Collections.sort(mixed, Comparator.reverseOrder());
        System.out.println("倒序：" + mixed);
        Collections.sort(mixed, (x, y) -> Integer.compare(x.minor, y.minor));
        System.out.println("只按 minor 排：" + mixed);

        section("tree-map-key");
        Map<Object, String> map = new TreeMap<>();
        map.put("a", "first");
        try {
            map.put(new Object(), "second");
            System.out.println("没抛异常");
        } catch (ClassCastException e) {
            System.out.println("非 Comparable 的 key：第二次 put 时抛 ClassCastException");
        }

        section("class-cast");
        Set<Object> mixedTypes = new TreeSet<>();
        mixedTypes.add("a");
        try {
            mixedTypes.add(1);
            System.out.println("没抛异常");
        } catch (ClassCastException e) {
            System.out.println("String 与 Integer 不能比：第二次 add 抛 ClassCastException");
        }

        section("bigdecimal");
        BigDecimal four = new BigDecimal("4.0");
        BigDecimal fourZeros = new BigDecimal("4.00");
        System.out.println("4.0.compareTo(4.00) = " + four.compareTo(fourZeros) + "，但 equals = " + four.equals(fourZeros));
        Set<BigDecimal> decimals = new TreeSet<>();
        decimals.add(four);
        decimals.add(fourZeros);
        System.out.println("TreeSet 里剩 " + decimals.size() + " 个（自然顺序认为相等）");
        System.out.println("HashSet 里 " + new HashSet<>(Arrays.asList(four, fourZeros)).size() + " 个（equals 认为不等）");

        section("null-npe");
        try {
            v12.compareTo(null);
            System.out.println("没抛异常");
        } catch (NullPointerException e) {
            System.out.println("compareTo(null) 抛 NullPointerException");
        }

        section("compareto");
        System.out.println("\"apple\".compareTo(\"fig\") = " + "apple".compareTo("fig") + "（码点差，负数表示在前）");
        System.out.println("\"fig\".compareTo(\"apple\") = " + "fig".compareTo("apple"));
        String[] words = {"pear", "apple", "fig"};
        Arrays.sort(words);
        System.out.println("Arrays.sort 就是反复调它：" + Arrays.toString(words));
    }
}
