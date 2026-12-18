import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Function;
import java.util.function.Predicate;

/** FunctionalInterface：声明接口是函数式接口，供编译器检查 */
public class FunctionalInterfaceJob113 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    @FunctionalInterface
    interface Calculator {
        int apply(int left, int right);
    }

    @FunctionalInterface
    interface Named {
        String name();

        default String upperName() {
            return name().toUpperCase();
        }

        static Named of(String name) {
            return () -> name;
        }

        boolean equals(Object other);
    }

    interface Plain {
        int run();
    }

    public static void main(String[] args) {
        section("annotation-present");
        System.out.println("Calculator 有注解: " + Calculator.class.isAnnotationPresent(FunctionalInterface.class));
        System.out.println("Predicate 有注解: " + Predicate.class.isAnnotationPresent(FunctionalInterface.class));
        System.out.println("Function 有注解: " + Function.class.isAnnotationPresent(FunctionalInterface.class));
        System.out.println("Comparator 有注解: " + Comparator.class.isAnnotationPresent(FunctionalInterface.class));
        System.out.println("Plain 有注解: " + Plain.class.isAnnotationPresent(FunctionalInterface.class));

        section("lambda-and-method-reference");
        Calculator add = (left, right) -> left + right;
        Calculator max = Math::max;
        System.out.println("add.apply(2, 3): " + add.apply(2, 3));
        System.out.println("max.apply(2, 3): " + max.apply(2, 3));
        Plain plain = () -> 7;
        System.out.println("未标注注解的 Plain 也能用 lambda: " + plain.run());

        section("default-and-object-methods");
        Named named = () -> "alice";
        System.out.println("named.name(): " + named.name());
        System.out.println("named.upperName(): " + named.upperName());
        System.out.println("Named.of(\"bob\").name(): " + Named.of("bob").name());
        System.out.println("named.equals(\"alice\"): " + named.equals("alice"));

        section("meta-annotations");
        Retention retention = FunctionalInterface.class.getAnnotation(Retention.class);
        Target target = FunctionalInterface.class.getAnnotation(Target.class);
        System.out.println("Retention -> " + retention.value());
        System.out.println("Target -> " + Arrays.toString(target.value()));
    }
}
