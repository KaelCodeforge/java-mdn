import java.util.function.IntToLongFunction;

/** IntToLongFunction：接收 int、返回 long */
public class IntToLongFunctionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static long factorial(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        section("intro");
        IntToLongFunction square = v -> (long) v * v;
        System.out.println("square.applyAsLong(100000): " + square.applyAsLong(100000));

        section("apply-as-long-basic");
        IntToLongFunction widen = v -> v;
        IntToLongFunction negateLong = v -> -(long) v;
        System.out.println("widen.applyAsLong(-7): " + widen.applyAsLong(-7));
        System.out.println("negateLong.applyAsLong(Integer.MIN_VALUE): " + negateLong.applyAsLong(Integer.MIN_VALUE));
        IntToLongFunction fact = IntToLongFunctionBasics::factorial;
        System.out.println("fact.applyAsLong(10): " + fact.applyAsLong(10));
        System.out.println("fact.applyAsLong(20): " + fact.applyAsLong(20));

        section("apply-as-long-overflow");
        IntToLongFunction intOverflow = v -> v * v;
        System.out.println("先乘 int 再拓宽: " + intOverflow.applyAsLong(100000));
        System.out.println("先转 long 再乘: " + square.applyAsLong(100000));

        section("apply-as-long-exceeds-int");
        IntToLongFunction toMillis = seconds -> seconds * 1000L;
        System.out.println("toMillis.applyAsLong(3_000_000): " + toMillis.applyAsLong(3_000_000));
    }
}
