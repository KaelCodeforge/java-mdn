import java.util.function.Supplier;
import java.util.stream.Stream;

/** Supplier：不接收参数、每次调用产出一个结果 */
public class SupplierBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-basics");
        Supplier<String> greeting = () -> "你好";
        System.out.println("greeting.get(): " + greeting.get());
        Supplier<Integer> answer = () -> 42;
        System.out.println("answer.get(): " + answer.get());
        System.out.println("Supplier 是函数式接口: " + Supplier.class.isAnnotationPresent(FunctionalInterface.class));
        System.out.println("Supplier 是接口: " + Supplier.class.isInterface());

        section("get-basic");
        Supplier<String> fixed = () -> "constant";
        System.out.println("第一次 get(): " + fixed.get());
        System.out.println("第二次 get(): " + fixed.get());
        System.out.println("两次结果内容相等: " + fixed.get().equals(fixed.get()));
        Supplier<Double> pi = () -> 3.14;
        System.out.println("pi.get(): " + pi.get());

        section("get-lazy");
        StringBuilder log = new StringBuilder();
        Supplier<String> lazy = () -> {
            log.append("计算了;");
            return "expensive-result";
        };
        System.out.println("创建后还没调用，log=[" + log + "]");
        System.out.println("调用结果: " + lazy.get());
        System.out.println("调用后 log=[" + log + "]");

        section("get-stateful");
        Supplier<Integer> sequence = new Supplier<Integer>() {
            private int next = 1;

            @Override
            public Integer get() {
                return next++;
            }
        };
        System.out.println("连续三次: " + sequence.get() + ", " + sequence.get() + ", " + sequence.get());
        System.out.println("Stream.generate 取前 4 个: "
                + java.util.Arrays.toString(Stream.generate(sequence).limit(4).toArray()));

        section("get-null");
        Supplier<String> nothing = () -> null;
        System.out.println("nothing.get(): " + nothing.get());
        Supplier<String> tricky = new Supplier<String>() {
            @Override
            public String get() {
                return "computed";
            }
        };
        System.out.println("匿名类实现: " + tricky.get());

        section("get-exception");
        Supplier<Integer> broken = () -> {
            throw new IllegalStateException("供应者内部失败");
        };
        try {
            broken.get();
        } catch (IllegalStateException e) {
            System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        Supplier<Integer> parse = () -> Integer.parseInt("abc");
        try {
            parse.get();
        } catch (NumberFormatException e) {
            System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}
