import java.util.function.ToIntBiFunction;

/** ToIntBiFunction：接收两个参数、返回一个 int 结果的函数 */
public class ToIntBiFunctionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-basics");
        ToIntBiFunction<Integer, Integer> add = (left, right) -> left + right;
        System.out.println("add.applyAsInt(2, 3): " + add.applyAsInt(2, 3));
        ToIntBiFunction<String, Character> countChar = (text, target) -> {
            int count = 0;
            for (int i = 0; i < text.length(); i++) {
                if (text.charAt(i) == target) {
                    count++;
                }
            }
            return count;
        };
        System.out.println("countChar.applyAsInt(\"banana\", 'a'): " + countChar.applyAsInt("banana", 'a'));
        System.out.println("是函数式接口: " + ToIntBiFunction.class.isAnnotationPresent(FunctionalInterface.class));

        section("apply-as-int-basic");
        ToIntBiFunction<String, String> compareLength = (left, right) -> left.length() - right.length();
        System.out.println("compareLength.applyAsInt(\"apple\", \"fig\"): " + compareLength.applyAsInt("apple", "fig"));
        ToIntBiFunction<String, String> indexOf = String::indexOf;
        System.out.println("indexOf.applyAsInt(\"hello\", \"l\"): " + indexOf.applyAsInt("hello", "l"));
        System.out.println("indexOf.applyAsInt(\"hello\", \"z\"): " + indexOf.applyAsInt("hello", "z"));
        ToIntBiFunction<String, Integer> digitFrom = (text, index) -> text.charAt(index) - '0';
        System.out.println("digitFrom.applyAsInt(\"7up\", 0): " + digitFrom.applyAsInt("7up", 0));

        section("apply-as-int-overflow");
        ToIntBiFunction<Integer, Integer> multiply = (left, right) -> left * right;
        System.out.println("multiply.applyAsInt(100000, 100000): " + multiply.applyAsInt(100000, 100000));
        System.out.println("multiply.applyAsInt(Integer.MAX_VALUE, 2): " + multiply.applyAsInt(Integer.MAX_VALUE, 2));
        ToIntBiFunction<Integer, Integer> max = Math::max;
        System.out.println("max.applyAsInt(-3, -9): " + max.applyAsInt(-3, -9));

        section("apply-as-int-null");
        ToIntBiFunction<String, Integer> lengthOrZero = (text, fallback) -> text == null ? fallback : text.length();
        System.out.println("lengthOrZero.applyAsInt(null, -1): " + lengthOrZero.applyAsInt(null, -1));
        System.out.println("lengthOrZero.applyAsInt(\"abc\", -1): " + lengthOrZero.applyAsInt("abc", -1));

        section("apply-as-int-exception");
        ToIntBiFunction<String, Integer> parse = (text, radix) -> Integer.parseInt(text, radix);
        System.out.println("parse.applyAsInt(\"ff\", 16): " + parse.applyAsInt("ff", 16));
        try {
            parse.applyAsInt("12x", 10);
        } catch (NumberFormatException e) {
            System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            parse.applyAsInt("10", 1);
        } catch (NumberFormatException e) {
            System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}
