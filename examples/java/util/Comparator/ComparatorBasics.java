import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

/** Comparator 的成员示例：compare/equals 契约、工厂方法、thenComparing 链与 null 处理 */
public class ComparatorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class Person {
        final String name;
        final String city;
        final int age;
        final long id;
        final double score;

        Person(String name, String city, int age, long id, double score) {
            this.name = name;
            this.city = city;
            this.age = age;
            this.id = id;
            this.score = score;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    static class ByLength implements Comparator<String> {
        @Override
        public int compare(String a, String b) {
            return Integer.compare(a.length(), b.length());
        }

        @Override
        public boolean equals(Object other) {
            return other instanceof ByLength;
        }

        @Override
        public int hashCode() {
            return ByLength.class.hashCode();
        }
    }

    static String names(List<Person> people) {
        List<String> out = new ArrayList<String>();
        for (Person p : people) {
            out.add(p.name);
        }
        return out.toString();
    }

    static List<String> words(String... values) {
        return new ArrayList<String>(Arrays.asList(values));
    }

    static List<Person> people() {
        return new ArrayList<Person>(Arrays.asList(
                new Person("dave", "Beijing", 30, 2L, 92.5),
                new Person("alice", "Beijing", 25, 4L, 88.0),
                new Person("bob", "Shanghai", 22, 1L, 75.25),
                new Person("carol", "Beijing", 28, 3L, 60.5)));
    }

    public static void main(String[] args) {
        section("class-overview");
        Comparator<String> overviewByLength = Comparator.comparingInt(String::length);
        List<String> overviewList = words("pear", "fig", "banana", "apple");
        Collections.sort(overviewList, overviewByLength);
        System.out.println("List 按外部比较器排序 -> " + overviewList);
        TreeSet<String> overviewSet = new TreeSet<String>(overviewByLength.thenComparing(Comparator.naturalOrder()));
        overviewSet.addAll(words("pear", "fig", "banana", "apple"));
        System.out.println("TreeSet 按外部比较器保持顺序 -> " + overviewSet);
        TreeSet<String> caseInsensitive = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
        caseInsensitive.add("a");
        caseInsensitive.add("A");
        System.out.println("与 equals 不一致的比较器：\"a\" 与 \"A\" 被视为重复，size -> " + caseInsensitive.size());

        section("compare-basic");
        Comparator<String> byLength = (a, b) -> Integer.compare(a.length(), b.length());
        System.out.println("compare(\"pear\", \"fig\") -> " + byLength.compare("pear", "fig"));
        System.out.println("compare(\"fig\", \"pear\") -> " + byLength.compare("fig", "pear"));
        System.out.println("compare(\"fig\", \"fig\") -> " + byLength.compare("fig", "fig"));
        List<String> list = words("pear", "fig", "banana", "apple");
        Collections.sort(list, byLength);
        System.out.println("按长度升序 -> " + list);

        section("compare-null-and-cast");
        Comparator<String> naive = (a, b) -> Integer.compare(a.length(), b.length());
        try {
            naive.compare(null, "a");
        } catch (NullPointerException e) {
            System.out.println("比较器不允许 null 时 -> " + e.getClass().getSimpleName());
        }
        Comparator<String> nullFriendly = Comparator.nullsFirst(naive);
        System.out.println("允许 null 的比较器 compare(null, \"a\") -> " + nullFriendly.compare(null, "a"));
        Comparator<Object> raw = (a, b) -> ((Comparable<Object>) a).compareTo(b);
        try {
            raw.compare("a", Integer.valueOf(1));
        } catch (ClassCastException e) {
            System.out.println("类型无法互相比较时 -> " + e.getClass().getSimpleName());
        }

        section("equals-basic");
        ByLength a = new ByLength();
        ByLength b = new ByLength();
        System.out.println("同一个实例 equals 自己 -> " + a.equals(a));
        System.out.println("按排序规则重写 equals 的两个实例 -> " + a.equals(b));
        Comparator<String> lambda1 = (x, y) -> Integer.compare(x.length(), y.length());
        Comparator<String> lambda2 = (x, y) -> Integer.compare(x.length(), y.length());
        System.out.println("两个 Lambda 默认按对象身份比较 -> " + lambda1.equals(lambda2));
        System.out.println("同一个 Lambda 引用 -> " + lambda1.equals(lambda1));
        System.out.println("重写 equals 的比较器与 Lambda 比较 -> " + a.equals(lambda1));

        section("reversed-basic");
        Comparator<String> byLen = (x, y) -> Integer.compare(x.length(), y.length());
        Comparator<String> reversed = byLen.reversed();
        System.out.println("原比较器 compare(\"apple\", \"fig\") -> " + byLen.compare("apple", "fig"));
        System.out.println("reversed compare(\"apple\", \"fig\") -> " + reversed.compare("apple", "fig"));
        List<String> desc = words("pear", "fig", "banana", "apple");
        Collections.sort(desc, reversed);
        System.out.println("按长度降序 -> " + desc);
        List<String> back = words("pear", "fig", "banana", "apple");
        Collections.sort(back, reversed.reversed());
        System.out.println("reversed().reversed() 恢复长度升序 -> " + back);

        section("thenComparing-basic");
        Comparator<String> natural = Comparator.naturalOrder();
        Comparator<String> byLengthThenNatural = Comparator.comparingInt(String::length).thenComparing(natural);
        List<String> mixed = words("bb", "a", "aa", "b");
        Collections.sort(mixed, byLengthThenNatural);
        System.out.println("先长度后自然顺序 -> " + mixed);
        Comparator<String> length = Comparator.comparingInt(String::length);
        try {
            length.thenComparing((Comparator<String>) null);
        } catch (NullPointerException e) {
            System.out.println("other 为 null -> " + e.getClass().getSimpleName());
        }

        section("thenComparing-key-extractor");
        Comparator<String> byLengthThenLower = Comparator.comparingInt(String::length)
                .thenComparing(s -> s.toLowerCase());
        List<String> words2 = words("bb", "a", "aa", "b", "Ab");
        Collections.sort(words2, byLengthThenLower);
        System.out.println("先长度后小写形式 -> " + words2);
        Comparator<String> lengthOnly = Comparator.comparingInt(String::length);
        try {
            lengthOnly.thenComparing((Function<String, String>) null);
        } catch (NullPointerException e) {
            System.out.println("keyExtractor 为 null -> " + e.getClass().getSimpleName());
        }

        section("thenComparing-key-extractor-comparator");
        Comparator<String> byFirstThenLengthDesc = Comparator.comparing((String s) -> s.substring(0, 1))
                .thenComparing(String::length, Comparator.reverseOrder());
        List<String> words3 = words("banana", "apple", "fig", "kiwi", "avocado");
        Collections.sort(words3, byFirstThenLengthDesc);
        System.out.println("先首字母、同首字母按长度降序 -> " + words3);
        Comparator<String> byFirst = Comparator.comparing((String s) -> s.substring(0, 1));
        try {
            byFirst.thenComparing(s -> s, (Comparator<String>) null);
        } catch (NullPointerException e) {
            System.out.println("keyComparator 为 null -> " + e.getClass().getSimpleName());
        }

        section("thenComparingInt-basic");
        Comparator<Person> cityThenAge = Comparator.comparing((Person p) -> p.city)
                .thenComparingInt((Person p) -> p.age);
        List<Person> p1 = people();
        Collections.sort(p1, cityThenAge);
        System.out.println("先城市后年龄 -> " + names(p1));
        try {
            cityThenAge.thenComparingInt((ToIntFunction<Person>) null);
        } catch (NullPointerException e) {
            System.out.println("keyExtractor 为 null -> " + e.getClass().getSimpleName());
        }

        section("thenComparingLong-basic");
        Comparator<Person> cityThenId = Comparator.comparing((Person p) -> p.city)
                .thenComparingLong((Person p) -> p.id);
        List<Person> p2 = people();
        Collections.sort(p2, cityThenId);
        System.out.println("先城市后 id -> " + names(p2));
        try {
            cityThenId.thenComparingLong((ToLongFunction<Person>) null);
        } catch (NullPointerException e) {
            System.out.println("keyExtractor 为 null -> " + e.getClass().getSimpleName());
        }

        section("thenComparingDouble-basic");
        Comparator<Person> cityThenScore = Comparator.comparing((Person p) -> p.city)
                .thenComparingDouble((Person p) -> p.score);
        List<Person> p3 = people();
        Collections.sort(p3, cityThenScore);
        System.out.println("先城市后分数 -> " + names(p3));
        try {
            cityThenScore.thenComparingDouble((ToDoubleFunction<Person>) null);
        } catch (NullPointerException e) {
            System.out.println("keyExtractor 为 null -> " + e.getClass().getSimpleName());
        }

        section("comparing-basic");
        Comparator<String> byWordLength = Comparator.comparing(String::length);
        List<String> w1 = words("pear", "fig", "banana", "apple");
        Collections.sort(w1, byWordLength);
        System.out.println("按长度升序 -> " + w1);
        System.out.println("按长度比较 (fig, apple) -> " + byWordLength.compare("fig", "apple"));
        try {
            Comparator.comparing((Function<String, String>) null);
        } catch (NullPointerException e) {
            System.out.println("keyExtractor 为 null -> " + e.getClass().getSimpleName());
        }

        section("comparing-with-comparator");
        Comparator<Person> byNameIgnoreCase = Comparator.comparing((Person p) -> p.name,
                String.CASE_INSENSITIVE_ORDER);
        List<Person> p4 = people();
        Collections.sort(p4, byNameIgnoreCase);
        System.out.println("姓名忽略大小写排序 -> " + names(p4));
        try {
            Comparator.comparing((Function<Person, String>) null, String.CASE_INSENSITIVE_ORDER);
        } catch (NullPointerException e) {
            System.out.println("keyExtractor 为 null -> " + e.getClass().getSimpleName());
        }
        try {
            Comparator.comparing((Person p) -> p.name, (Comparator<String>) null);
        } catch (NullPointerException e) {
            System.out.println("keyComparator 为 null -> " + e.getClass().getSimpleName());
        }

        section("comparingInt-basic");
        Comparator<Person> byAge = Comparator.comparingInt((Person p) -> p.age);
        List<Person> p5 = people();
        Collections.sort(p5, byAge);
        System.out.println("按年龄升序 -> " + names(p5));
        System.out.println("compare(age 30, age 22) -> " + byAge.compare(
                new Person("dave", "Beijing", 30, 2L, 92.5), new Person("bob", "Shanghai", 22, 1L, 75.25)));
        try {
            Comparator.comparingInt((ToIntFunction<Person>) null);
        } catch (NullPointerException e) {
            System.out.println("keyExtractor 为 null -> " + e.getClass().getSimpleName());
        }

        section("comparingLong-basic");
        Comparator<Person> byId = Comparator.comparingLong((Person p) -> p.id);
        List<Person> p6 = people();
        Collections.sort(p6, byId);
        System.out.println("按 id 升序 -> " + names(p6));
        try {
            Comparator.comparingLong((ToLongFunction<Person>) null);
        } catch (NullPointerException e) {
            System.out.println("keyExtractor 为 null -> " + e.getClass().getSimpleName());
        }

        section("comparingDouble-basic");
        Comparator<Person> byScore = Comparator.comparingDouble((Person p) -> p.score);
        List<Person> p7 = people();
        Collections.sort(p7, byScore);
        System.out.println("按分数升序 -> " + names(p7));
        try {
            Comparator.comparingDouble((ToDoubleFunction<Person>) null);
        } catch (NullPointerException e) {
            System.out.println("keyExtractor 为 null -> " + e.getClass().getSimpleName());
        }

        section("naturalOrder-basic");
        Comparator<String> naturalOrder = Comparator.naturalOrder();
        List<String> n1 = words("pear", "fig", "banana", "apple");
        Collections.sort(n1, naturalOrder);
        System.out.println("自然顺序 -> " + n1);
        System.out.println("compare(\"apple\", \"fig\") -> " + naturalOrder.compare("apple", "fig"));
        try {
            naturalOrder.compare(null, "a");
        } catch (NullPointerException e) {
            System.out.println("比较 null -> " + e.getClass().getSimpleName());
        }
        Comparator rawNatural = Comparator.naturalOrder();
        try {
            rawNatural.compare("a", Integer.valueOf(1));
        } catch (ClassCastException e) {
            System.out.println("元素类型不可互相比较 -> " + e.getClass().getSimpleName());
        }

        section("reverseOrder-basic");
        Comparator<String> reverseOrder = Comparator.reverseOrder();
        List<String> n2 = words("pear", "fig", "banana", "apple");
        Collections.sort(n2, reverseOrder);
        System.out.println("逆自然顺序 -> " + n2);
        System.out.println("compare(\"apple\", \"fig\") -> " + reverseOrder.compare("apple", "fig"));
        try {
            reverseOrder.compare(null, "a");
        } catch (NullPointerException e) {
            System.out.println("比较 null -> " + e.getClass().getSimpleName());
        }

        section("nullsFirst-basic");
        List<String> withNull = words("pear", null, "fig", null, "apple");
        Comparator<String> nullsFirst = Comparator.nullsFirst(Comparator.naturalOrder());
        Collections.sort(withNull, nullsFirst);
        System.out.println("null 在前、非 null 升序 -> " + withNull);
        System.out.println("compare(null, null) -> " + nullsFirst.compare(null, null));
        System.out.println("compare(null, \"a\") -> " + nullsFirst.compare(null, "a"));
        Comparator<String> nullsFirstNoOrder = Comparator.nullsFirst(null);
        List<String> anyOrder = words("pear", null, "fig", null, "apple");
        Collections.sort(anyOrder, nullsFirstNoOrder);
        System.out.println("comparator 为 null 时非 null 视为相等（稳定排序保持原序）-> " + anyOrder);
        System.out.println("非 null 之间 compare -> " + nullsFirstNoOrder.compare("pear", "fig"));

        section("nullsLast-basic");
        List<String> withNull2 = words("pear", null, "fig", "apple");
        Comparator<String> nullsLast = Comparator.nullsLast(Comparator.naturalOrder());
        Collections.sort(withNull2, nullsLast);
        System.out.println("非 null 升序、null 在后 -> " + withNull2);
        System.out.println("compare(null, null) -> " + nullsLast.compare(null, null));
        System.out.println("compare(\"a\", null) -> " + nullsLast.compare("a", null));
        Comparator<String> nullsLastNoOrder = Comparator.nullsLast(null);
        List<String> anyOrder2 = words("pear", null, "fig", null, "apple");
        Collections.sort(anyOrder2, nullsLastNoOrder);
        System.out.println("comparator 为 null 时非 null 视为相等（稳定排序保持原序）-> " + anyOrder2);
        System.out.println("非 null 之间 compare -> " + nullsLastNoOrder.compare("pear", "fig"));
    }
}
