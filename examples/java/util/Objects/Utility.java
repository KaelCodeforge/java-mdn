import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

/** Objects 的 9 个静态方法：判空、比较、哈希、转字符串，全是空指针与样板代码的止痛药 */
public class Utility {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class Point {
        final int x;
        final int y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof Point)) return false;
            Point p = (Point) o;
            return x == p.x && y == p.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }

        @Override
        public String toString() {
            return "Point(" + x + ", " + y + ")";
        }
    }

    public static void main(String[] args) {
        section("equals");
        System.out.println("两边都是 null: " + Objects.equals(null, null));
        System.out.println("一边 null: " + Objects.equals("a", null));
        System.out.println("内容相同: " + Objects.equals(new String("hi"), "hi"));
        System.out.println("值对象相同: " + Objects.equals(new Point(1, 2), new Point(1, 2)));

        section("hash-code");
        System.out.println("null 的哈希值规定为: " + Objects.hashCode(null));
        System.out.println("字符串: " + Objects.hashCode("abc"));
        System.out.println("与直接调用一致: " + "abc".hashCode());

        section("hash");
        System.out.println("单个: " + Objects.hash("abc"));
        System.out.println("三个参数: " + Objects.hash(1, "a", true));
        Point p = new Point(3, 4);
        System.out.println("与手写 hashCode 一致: " + (p.hashCode() == Objects.hash(3, 4)));

        section("deep-equals");
        int[] a1 = {1, 2};
        int[] a2 = {1, 2};
        System.out.println("两个 int[] 直接 equals: " + a1.equals(a2));
        System.out.println("用 Objects.deepEquals: " + Objects.deepEquals(a1, a2));
        Object[] nested1 = {new int[] {1}, "x"};
        Object[] nested2 = {new int[] {1}, "x"};
        System.out.println("嵌套数组: " + Objects.deepEquals(nested1, nested2));

        section("is-null");
        System.out.println("null: " + Objects.isNull(null));
        System.out.println("非 null: " + Objects.isNull("有东西"));

        section("non-null");
        System.out.println("有东西: " + Objects.nonNull("有东西"));
        System.out.println("null: " + Objects.nonNull(null));

        section("require-non-null");
        String ok = Objects.requireNonNull("合法的");
        System.out.println("非 null 原样返回: " + ok);
        try {
            Objects.requireNonNull(null);
        } catch (NullPointerException e) {
            System.out.println("null 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }

        section("require-non-null-message");
        try {
            Objects.requireNonNull(null, "name 不能为空");
        } catch (NullPointerException e) {
            System.out.println("带消息: " + e.getMessage());
        }

        section("require-non-null-supplier");
        final int[] calls = {0};
        String present = Objects.requireNonNull("有值", () -> {
            calls[0]++;
            return "不该被调用";
        });
        System.out.println("非 null 时 supplier 没被调用: " + (calls[0] == 0) + "，原样返回 " + present);
        try {
            Objects.requireNonNull(null, () -> {
                calls[0]++;
                return "延迟拼出来的消息";
            });
        } catch (NullPointerException e) {
            System.out.println("null 时才拼消息: " + e.getMessage() + "，supplier 共调用 " + calls[0] + " 次");
        }

        section("to-string");
        System.out.println("非 null 调 toString: " + Objects.toString(new Point(1, 2)));
        System.out.println("null 给 \"(空)\": " + Objects.toString(null, "(空)"));

        section("to-string-default");
        System.out.println("不给默认值: " + Objects.toString(null));
        System.out.println("本身是字符串 \"null\": " + Objects.toString("null", "(空)"));

        section("compare");
        Comparator<String> byLength = Comparator.comparingInt(String::length);
        System.out.println("短的在前: " + Objects.compare("aa", "b", byLength));
        System.out.println("反过来: " + Objects.compare("b", "aa", byLength));
        System.out.println("一样: " + Objects.compare("a", "b", byLength));
        try {
            Objects.compare("a", null, byLength);
        } catch (NullPointerException e) {
            System.out.println("任一参数为 null 就抛: " + e.getClass().getSimpleName());
        }

        section("array-tostring");
        System.out.println("toString 拿到的是 [I@… 这种地址串: " + Objects.toString(a1).startsWith("[I@"));
        System.out.println("数组要用 Arrays.toString: " + Arrays.toString(a1));
    }
}
