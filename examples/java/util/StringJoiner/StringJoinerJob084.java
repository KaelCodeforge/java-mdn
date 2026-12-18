import java.util.Arrays;
import java.util.List;
import java.util.StringJoiner;
import java.util.stream.Collectors;

public class StringJoinerJob084 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-basic");
        StringJoiner sj = new StringJoiner(":", "[", "]");
        sj.add("George").add("Sally").add("Fred");
        System.out.println("带前后缀: " + sj);
        StringJoiner plain = new StringJoiner(", ");
        System.out.println("空 joiner 默认 toString: [" + plain + "]");
        plain.add("a").add("b");
        System.out.println("追加元素后: " + plain);

        section("constructors-null");
        try {
            new StringJoiner(null);
        } catch (NullPointerException e) {
            System.out.println("delimiter 为 null -> " + e.getClass().getSimpleName());
        }
        try {
            new StringJoiner(":", "[", null);
        } catch (NullPointerException e) {
            System.out.println("suffix 为 null -> " + e.getClass().getSimpleName());
        }
        try {
            new StringJoiner(":", null, "]");
        } catch (NullPointerException e) {
            System.out.println("prefix 为 null -> " + e.getClass().getSimpleName());
        }

        section("add-basic");
        StringJoiner joiner = new StringJoiner(", ");
        StringJoiner returned = joiner.add("one");
        System.out.println("add 返回自身 -> " + (returned == joiner));
        joiner.add("two").add(null).add("");
        System.out.println("含 null 与空串 -> [" + joiner + "]");

        section("length-basic");
        StringJoiner sized = new StringJoiner("-", "[", "]");
        System.out.println("空时 length()=" + sized.length() + "，toString()=\"" + sized + "\"");
        sized.add("alpha").add("beta");
        System.out.println("添加后 length()=" + sized.length() + "，toString().length()=" + sized.toString().length());
        System.out.println("两者相等 -> " + (sized.length() == sized.toString().length()));
        StringJoiner ev = new StringJoiner(",", "{", "}");
        ev.setEmptyValue("{}");
        System.out.println("设了 emptyValue 的空 joiner length()=" + ev.length());

        section("merge-basic");
        StringJoiner left = new StringJoiner(", ", "[", "]");
        left.add("a");
        StringJoiner right = new StringJoiner("-", "{", "}");
        right.add("b").add("c");
        StringJoiner mergeRet = left.merge(right);
        System.out.println("merge 返回自身 -> " + (mergeRet == left));
        System.out.println("不同分隔符合并 -> " + left);
        StringJoiner target = new StringJoiner(":");
        target.add("x");
        StringJoiner empty = new StringJoiner("|");
        target.merge(empty);
        System.out.println("合并空 joiner 无效果 -> " + target);
        try {
            left.merge(null);
        } catch (NullPointerException e) {
            System.out.println("merge(null) -> " + e.getClass().getSimpleName());
        }

        section("setEmptyValue-basic");
        StringJoiner emptySet = new StringJoiner(", ", "{", "}");
        StringJoiner self = emptySet.setEmptyValue("{}");
        System.out.println("setEmptyValue 返回自身 -> " + (self == emptySet));
        System.out.println("空时 toString: " + emptySet + "，length: " + emptySet.length());
        emptySet.add("");
        System.out.println("add(\"\") 之后不再为空: [" + emptySet + "]");
        try {
            emptySet.setEmptyValue(null);
        } catch (NullPointerException e) {
            System.out.println("setEmptyValue(null) -> " + e.getClass().getSimpleName());
        }

        section("toString-basic");
        StringJoiner out = new StringJoiner(" | ", "<", ">");
        System.out.println("空: " + out);
        out.add("x");
        System.out.println("一个元素: " + out);
        out.add("y").add("z");
        System.out.println("三个元素: " + out);
        StringJoiner withEmpty = new StringJoiner(", ");
        withEmpty.setEmptyValue("(none)");
        System.out.println("setEmptyValue 后: " + withEmpty);

        section("class-stream");
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4);
        String commaSeparatedNumbers = numbers.stream()
            .map(i -> i.toString())
            .collect(Collectors.joining(", "));
        System.out.println("Collectors.joining -> " + commaSeparatedNumbers);
        String formatted = numbers.stream()
            .map(i -> i.toString())
            .collect(Collectors.joining(":", "[", "]"));
        System.out.println("带前后缀的 joining -> " + formatted);
    }
}
