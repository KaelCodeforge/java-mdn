import java.util.function.ToIntFunction;

/** ToIntFunction：接收一个参数、返回一个 int 结果的函数 */
public class ToIntFunctionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-basics");
        ToIntFunction<String> length = String::length;
        System.out.println("length.applyAsInt(\"java\"): " + length.applyAsInt("java"));
        System.out.println("length.applyAsInt(\"\"): " + length.applyAsInt(""));
        ToIntFunction<Integer> doubleIt = value -> value * 2;
        System.out.println("doubleIt.applyAsInt(21): " + doubleIt.applyAsInt(21));
        System.out.println("是函数式接口: " + ToIntFunction.class.isAnnotationPresent(FunctionalInterface.class));

        section("apply-as-int-basic");
        ToIntFunction<String> hashCode = String::hashCode;
        System.out.println("hashCode.applyAsInt(\"abc\"): " + hashCode.applyAsInt("abc"));
        System.out.println("hashCode.applyAsInt(\"abc\") 再算一次: " + hashCode.applyAsInt("abc"));
        ToIntFunction<Character> digit = c -> Character.isDigit(c) ? Character.getNumericValue(c) : -1;
        System.out.println("digit.applyAsInt('7'): " + digit.applyAsInt('7'));
        System.out.println("digit.applyAsInt('x'): " + digit.applyAsInt('x'));

        section("apply-as-int-narrowing");
        ToIntFunction<Double> truncate = value -> (int) (double) value;
        System.out.println("truncate.applyAsInt(3.9): " + truncate.applyAsInt(3.9));
        System.out.println("truncate.applyAsInt(-3.9): " + truncate.applyAsInt(-3.9));
        ToIntFunction<Long> narrow = value -> (int) (long) value;
        System.out.println("narrow.applyAsInt(4294967296L): " + narrow.applyAsInt(4294967296L));
        System.out.println("narrow.applyAsInt(Long.MAX_VALUE): " + narrow.applyAsInt(Long.MAX_VALUE));
        ToIntFunction<Integer> overflow = value -> value + 1;
        System.out.println("overflow.applyAsInt(Integer.MAX_VALUE): " + overflow.applyAsInt(Integer.MAX_VALUE));
        System.out.println("overflow.applyAsInt(Integer.MIN_VALUE): " + overflow.applyAsInt(Integer.MIN_VALUE));

        section("apply-as-int-null");
        ToIntFunction<String> safeLength = text -> text == null ? 0 : text.length();
        System.out.println("safeLength.applyAsInt(null): " + safeLength.applyAsInt(null));
        System.out.println("safeLength.applyAsInt(\"abcd\"): " + safeLength.applyAsInt("abcd"));
        try {
            length.applyAsInt(null);
        } catch (NullPointerException e) {
            System.out.println("捕获: " + e.getClass().getSimpleName());
        }

        section("apply-as-int-exception");
        ToIntFunction<String> parse = Integer::parseInt;
        System.out.println("parse.applyAsInt(\"123\"): " + parse.applyAsInt("123"));
        try {
            parse.applyAsInt("12.5");
        } catch (NumberFormatException e) {
            System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        ToIntFunction<String> checked = text -> {
            if (text.isEmpty()) {
                throw new IllegalArgumentException("输入不能为空");
            }
            return text.length();
        };
        try {
            checked.applyAsInt("");
        } catch (IllegalArgumentException e) {
            System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}
