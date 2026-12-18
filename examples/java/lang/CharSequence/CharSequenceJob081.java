import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/** CharSequence 的只读访问、子序列与字符流示例（job081） */
public class CharSequenceJob081 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        CharSequence overview = "hello";
        System.out.println("实现类是 String -> " + overview.getClass().getSimpleName());
        System.out.println("length() -> " + overview.length() + "，charAt(1) -> " + overview.charAt(1));
        System.out.println("subSequence(1, 4) -> " + overview.subSequence(1, 4));
        System.out.println("toString() -> " + overview.toString());
        CharSequence overviewBuilder = new StringBuilder("world");
        System.out.println("StringBuilder 也是 CharSequence -> " + (overviewBuilder instanceof CharSequence));
        System.out.println("StringBuilder length() -> " + overviewBuilder.length() + "，charAt(0) -> " + overviewBuilder.charAt(0));

        section("charAt-basic");
        CharSequence charAtCs = "hello";
        System.out.println("charAt(0) -> " + charAtCs.charAt(0));
        System.out.println("charAt(length() - 1) -> " + charAtCs.charAt(charAtCs.length() - 1));
        System.out.println("charAt(1) 的 int 值 -> " + (int) charAtCs.charAt(1));
        CharSequence charAtBuilder = new StringBuilder("中文");
        System.out.println("StringBuilder charAt(0) -> " + charAtBuilder.charAt(0));
        CharSequence charAtSurrogate = "\uD83D\uDE00";
        System.out.println("代理对 length() -> " + charAtSurrogate.length());
        System.out.println("charAt(0) -> " + (int) charAtSurrogate.charAt(0) + "，charAt(1) -> " + (int) charAtSurrogate.charAt(1));
        try {
            charAtCs.charAt(-1);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("charAt(-1) -> " + ex.getClass().getName());
        }
        try {
            charAtCs.charAt(charAtCs.length());
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("charAt(length()) -> " + ex.getClass().getName());
        }
        try {
            new StringBuilder("x").charAt(5);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("StringBuilder 越界 -> " + ex.getClass().getName());
        }

        section("length-basic");
        CharSequence lengthEmpty = "";
        CharSequence lengthAscii = "hello";
        CharSequence lengthChinese = "中文";
        CharSequence lengthSurrogate = "\uD83D\uDE00";
        System.out.println("空序列 length() -> " + lengthEmpty.length());
        System.out.println("hello length() -> " + lengthAscii.length());
        System.out.println("中文字符串 length() -> " + lengthChinese.length());
        System.out.println("😀 的 length() -> " + lengthSurrogate.length() + "（按 16 位 char 计数）");
        System.out.println("StringBuilder length() -> " + new StringBuilder("abcd").length());

        section("subSequence-basic");
        CharSequence subCs = "hello";
        CharSequence sub = subCs.subSequence(1, 4);
        System.out.println("subSequence(1, 4) -> '" + sub + "'，类型 -> " + sub.getClass().getSimpleName());
        CharSequence subEmpty = subCs.subSequence(2, 2);
        System.out.println("start == end -> '" + subEmpty + "'，length() -> " + subEmpty.length());
        System.out.println("subSequence(0, length()) -> " + subCs.subSequence(0, subCs.length()));
        CharSequence subFromBuilder = new StringBuilder("abcdef").subSequence(2, 5);
        System.out.println("StringBuilder subSequence(2, 5) -> " + subFromBuilder);
        try {
            subCs.subSequence(-1, 2);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("start < 0 -> " + ex.getClass().getName());
        }
        try {
            subCs.subSequence(0, 6);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("end > length() -> " + ex.getClass().getName());
        }
        try {
            subCs.subSequence(3, 1);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("start > end -> " + ex.getClass().getName());
        }

        section("toString-basic");
        String toStringOriginal = "abc";
        CharSequence toStringAsString = toStringOriginal;
        System.out.println("String.toString() -> " + toStringAsString.toString());
        System.out.println("String 上返回的是原对象 -> " + (toStringAsString.toString() == toStringOriginal));
        CharSequence toStringAsBuilder = new StringBuilder("abc");
        String toStringText = toStringAsBuilder.toString();
        System.out.println("StringBuilder.toString() -> " + toStringText + "，类型 -> " + toStringText.getClass().getSimpleName());
        System.out.println("StringBuilder 每次返回新字符串 -> " + (toStringAsBuilder.toString() != toStringAsBuilder.toString()));
        System.out.println("内容相等 -> " + toStringText.equals(toStringOriginal));

        section("chars-basic");
        CharSequence charsCs = "abc";
        List<Integer> charsValues = charsCs.chars().boxed().collect(Collectors.toList());
        System.out.println("abc 的 chars() -> " + charsValues);
        System.out.println("char 总数 -> " + charsCs.chars().count());
        int[] charsArr = "AZ".chars().toArray();
        System.out.println("AZ 的 chars() 数组 -> " + Arrays.toString(charsArr));
        CharSequence charsMerged = "A\uD83D\uDE00";
        List<Integer> charsUnits = charsMerged.chars().boxed().collect(Collectors.toList());
        System.out.println("A😀 length() -> " + charsMerged.length() + "，chars() -> " + charsUnits);
        System.out.println("字面量 \"abc\".chars().sum() -> " + "abc".chars().sum());

        section("codePoints-basic");
        CharSequence cpAscii = "abc";
        System.out.println("abc 的 codePoints() -> " + cpAscii.codePoints().boxed().collect(Collectors.toList()));
        CharSequence cpMerged = "A\uD83D\uDE00";
        List<Integer> cpValues = cpMerged.codePoints().boxed().collect(Collectors.toList());
        System.out.println("A😀 的 codePoints() -> " + cpValues);
        System.out.println("codePoints 数量 -> " + cpMerged.codePoints().count());
        CharSequence cpLone = "A\uD83D";
        System.out.println("孤立高代理的 codePoints() -> " + cpLone.codePoints().boxed().collect(Collectors.toList()));
        System.out.println("String 字面量 \"😀\".codePoints().sum() -> " + "\uD83D\uDE00".codePoints().sum());
    }
}
