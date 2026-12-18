import java.util.function.LongToIntFunction;

/** LongToIntFunction：把一个 long 映射成 int */
public class LongToIntFunctionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        LongToIntFunction lastTwoDigits = v -> (int) Math.abs(v % 100);
        System.out.println("lastTwoDigits.applyAsInt(123456L): " + lastTwoDigits.applyAsInt(123456L));
        System.out.println("lastTwoDigits.applyAsInt(-42L): " + lastTwoDigits.applyAsInt(-42L));

        section("apply-as-int-basic");
        LongToIntFunction length = v -> Long.toString(v).length();
        System.out.println("length.applyAsInt(7L): " + length.applyAsInt(7L));
        System.out.println("length.applyAsInt(10000000000L): " + length.applyAsInt(10000000000L));
        LongToIntFunction sign = v -> v < 0 ? -1 : (v == 0 ? 0 : 1);
        System.out.println("sign.applyAsInt(Long.MIN_VALUE): " + sign.applyAsInt(Long.MIN_VALUE));
        System.out.println("sign.applyAsInt(0L): " + sign.applyAsInt(0L));
        System.out.println("sign.applyAsInt(Long.MAX_VALUE): " + sign.applyAsInt(Long.MAX_VALUE));

        section("apply-as-int-narrowing");
        LongToIntFunction cast = v -> (int) v;
        System.out.println("(int) 4294967297L: " + cast.applyAsInt(4294967297L));
        System.out.println("(int) 3000000000L: " + cast.applyAsInt(3000000000L));
        System.out.println("(int) -1L: " + cast.applyAsInt(-1L));
        System.out.println("(int) Long.MAX_VALUE: " + cast.applyAsInt(Long.MAX_VALUE));
        System.out.println("(int) Long.MIN_VALUE: " + cast.applyAsInt(Long.MIN_VALUE));

        section("apply-as-int-exact");
        LongToIntFunction exact = Math::toIntExact;
        try {
            exact.applyAsInt(3000000000L);
        } catch (ArithmeticException e) {
            System.out.println("exact.applyAsInt(3000000000L) 抛出: "
                    + e.getClass().getSimpleName() + " " + e.getMessage());
        }
        System.out.println("exact.applyAsInt(42L): " + exact.applyAsInt(42L));
    }
}
