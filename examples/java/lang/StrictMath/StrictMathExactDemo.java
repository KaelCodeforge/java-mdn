public class StrictMathExactDemo {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("multiplyExact-basic");
        System.out.println("StrictMath.multiplyExact(6, 7)      -> " + StrictMath.multiplyExact(6, 7));
        System.out.println("StrictMath.multiplyExact(-6, 7)     -> " + StrictMath.multiplyExact(-6, 7));
        System.out.println("StrictMath.multiplyExact(100000L, 100000L) -> " + StrictMath.multiplyExact(100000L, 100000L));
        System.out.println("StrictMath.multiplyExact(Integer.MAX_VALUE, 1) -> " + StrictMath.multiplyExact(Integer.MAX_VALUE, 1));

        section("multiplyExact-overflow");
        try {
            StrictMath.multiplyExact(Integer.MAX_VALUE, 2);
        } catch (ArithmeticException ex) {
            System.out.println("int 溢出 -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }
        try {
            StrictMath.multiplyExact(Long.MAX_VALUE, 2L);
        } catch (ArithmeticException ex) {
            System.out.println("long 溢出 -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }

        section("subtractExact-basic");
        System.out.println("StrictMath.subtractExact(10, 3)        -> " + StrictMath.subtractExact(10, 3));
        System.out.println("StrictMath.subtractExact(3, 10)        -> " + StrictMath.subtractExact(3, 10));
        System.out.println("StrictMath.subtractExact(0L, Long.MIN_VALUE + 1) -> " + StrictMath.subtractExact(0L, Long.MIN_VALUE + 1));
        System.out.println("StrictMath.subtractExact(Integer.MIN_VALUE, 0) -> " + StrictMath.subtractExact(Integer.MIN_VALUE, 0));

        section("subtractExact-overflow");
        try {
            StrictMath.subtractExact(Integer.MIN_VALUE, 1);
        } catch (ArithmeticException ex) {
            System.out.println("int 溢出 -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }
        try {
            StrictMath.subtractExact(Long.MIN_VALUE, 1L);
        } catch (ArithmeticException ex) {
            System.out.println("long 溢出 -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }

        section("toIntExact-basic");
        System.out.println("StrictMath.toIntExact(42L)           -> " + StrictMath.toIntExact(42L));
        System.out.println("StrictMath.toIntExact(-42L)          -> " + StrictMath.toIntExact(-42L));
        System.out.println("StrictMath.toIntExact(Integer.MAX_VALUE) -> " + StrictMath.toIntExact(Integer.MAX_VALUE));
        System.out.println("StrictMath.toIntExact(Integer.MIN_VALUE) -> " + StrictMath.toIntExact(Integer.MIN_VALUE));

        section("toIntExact-overflow");
        try {
            StrictMath.toIntExact(Integer.MAX_VALUE + 1L);
        } catch (ArithmeticException ex) {
            System.out.println("超出 int 上界 -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }
        try {
            StrictMath.toIntExact(Integer.MIN_VALUE - 1L);
        } catch (ArithmeticException ex) {
            System.out.println("低于 int 下界 -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }
    }
}
