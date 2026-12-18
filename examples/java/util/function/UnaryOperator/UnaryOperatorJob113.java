import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.UnaryOperator;

/** UnaryOperator：单操作数、输入输出同类型的函数式接口 */
public class UnaryOperatorJob113 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-basics");
        UnaryOperator<String> exclaim = text -> text + "!";
        System.out.println("exclaim.apply(\"java\"): " + exclaim.apply("java"));
        UnaryOperator<Integer> doubleIt = value -> value * 2;
        System.out.println("doubleIt.apply(21): " + doubleIt.apply(21));
        System.out.println("是函数式接口: " + UnaryOperator.class.isAnnotationPresent(FunctionalInterface.class));
        List<String> names = new ArrayList<String>(Arrays.asList("a", "b", "c"));
        names.replaceAll(exclaim);
        System.out.println("replaceAll 结果: " + names);

        section("identity-basic");
        UnaryOperator<String> identity = UnaryOperator.identity();
        System.out.println("identity.apply(\"abc\"): " + identity.apply("abc"));
        System.out.println("identity.apply(\"\"): [" + identity.apply("") + "]");
        UnaryOperator<Integer> boxed = UnaryOperator.<Integer>identity();
        System.out.println("boxed.apply(42): " + boxed.apply(42));

        section("identity-reference");
        String original = new String("同一个对象");
        System.out.println("identity() 原样返回同一引用: " + (identity.apply(original) == original));
        System.out.println("identity() 返回 null: " + identity.apply(null));
        List<String> untouched = new ArrayList<String>(Arrays.asList("x", "y"));
        untouched.replaceAll(UnaryOperator.<String>identity());
        System.out.println("replaceAll(identity) 结果: " + untouched);

        section("identity-composition");
        UnaryOperator<String> trim = String::trim;
        Function<String, String> before = identity.andThen(trim);
        Function<String, String> after = trim.andThen(identity);
        System.out.println("identity.andThen(trim): [" + before.apply("  hi  ") + "]");
        System.out.println("trim.andThen(identity): [" + after.apply("  hi  ") + "]");
    }
}
