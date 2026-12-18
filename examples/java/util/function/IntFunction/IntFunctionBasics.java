import java.util.function.IntFunction;

/** IntFunction：把 int 映射成任意类型的结果 */
public class IntFunctionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        IntFunction<String> label = n -> "item-" + n;
        System.out.println("label.apply(3): " + label.apply(3));
        IntFunction<Integer> square = n -> n * n;
        System.out.println("square.apply(5): " + square.apply(5));

        section("apply-basic");
        IntFunction<String> repeat = n -> {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) {
                sb.append('*');
            }
            return sb.toString();
        };
        System.out.println("repeat.apply(4): " + repeat.apply(4));
        System.out.println("repeat.apply(0): [" + repeat.apply(0) + "]");
        IntFunction<Integer> sign = n -> n > 0 ? 1 : (n < 0 ? -1 : 0);
        System.out.println("sign.apply(-10): " + sign.apply(-10)
                + ", sign.apply(0): " + sign.apply(0)
                + ", sign.apply(7): " + sign.apply(7));

        section("apply-array-factory");
        IntFunction<String[]> newArray = String[]::new;
        String[] arr = newArray.apply(3);
        System.out.println("newArray.apply(3).length: " + arr.length);
        IntFunction<int[]> ints = int[]::new;
        System.out.println("ints.apply(5).length: " + ints.apply(5).length);

        section("apply-null-result");
        IntFunction<String> onlyPositive = n -> n > 0 ? "正数" : null;
        System.out.println("onlyPositive.apply(1): " + onlyPositive.apply(1));
        System.out.println("onlyPositive.apply(-1): " + onlyPositive.apply(-1));
    }
}
