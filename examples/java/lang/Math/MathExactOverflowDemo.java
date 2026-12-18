public class MathExactOverflowDemo {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("incrementExact-basic");
        System.out.println("Math.incrementExact(41)   -> " + Math.incrementExact(41));
        System.out.println("Math.incrementExact(-1)   -> " + Math.incrementExact(-1));
        System.out.println("Math.incrementExact(41L)  -> " + Math.incrementExact(41L));
        System.out.println("Math.incrementExact(Long.MIN_VALUE) -> " + Math.incrementExact(Long.MIN_VALUE));

        section("incrementExact-overflow");
        try {
            Math.incrementExact(Integer.MAX_VALUE);
        } catch (ArithmeticException ex) {
            System.out.println("incrementExact(Integer.MAX_VALUE) -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }
        try {
            Math.incrementExact(Long.MAX_VALUE);
        } catch (ArithmeticException ex) {
            System.out.println("incrementExact(Long.MAX_VALUE)    -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }

        section("multiplyExact-basic");
        System.out.println("Math.multiplyExact(6, 7)                 -> " + Math.multiplyExact(6, 7));
        System.out.println("Math.multiplyExact(-6, 7)                -> " + Math.multiplyExact(-6, 7));
        System.out.println("Math.multiplyExact(100000L, 100000L)     -> " + Math.multiplyExact(100000L, 100000L));
        System.out.println("Math.multiplyExact(Long.MIN_VALUE, 1L)   -> " + Math.multiplyExact(Long.MIN_VALUE, 1L));

        section("multiplyExact-overflow");
        try {
            Math.multiplyExact(Integer.MAX_VALUE, 2);
        } catch (ArithmeticException ex) {
            System.out.println("multiplyExact(Integer.MAX_VALUE, 2) -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }
        try {
            Math.multiplyExact(Integer.MIN_VALUE, -1);
        } catch (ArithmeticException ex) {
            System.out.println("multiplyExact(Integer.MIN_VALUE, -1) -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }
        try {
            Math.multiplyExact(Long.MAX_VALUE, 2L);
        } catch (ArithmeticException ex) {
            System.out.println("multiplyExact(Long.MAX_VALUE, 2L) -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }

        section("negateExact-basic");
        System.out.println("Math.negateExact(5)             -> " + Math.negateExact(5));
        System.out.println("Math.negateExact(-5)            -> " + Math.negateExact(-5));
        System.out.println("Math.negateExact(0)             -> " + Math.negateExact(0));
        System.out.println("Math.negateExact(Long.MIN_VALUE + 1) -> " + Math.negateExact(Long.MIN_VALUE + 1));

        section("negateExact-overflow");
        try {
            Math.negateExact(Integer.MIN_VALUE);
        } catch (ArithmeticException ex) {
            System.out.println("negateExact(Integer.MIN_VALUE) -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }
        try {
            Math.negateExact(Long.MIN_VALUE);
        } catch (ArithmeticException ex) {
            System.out.println("negateExact(Long.MIN_VALUE)    -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }

        section("subtractExact-basic");
        System.out.println("Math.subtractExact(10, 3)           -> " + Math.subtractExact(10, 3));
        System.out.println("Math.subtractExact(3, 10)           -> " + Math.subtractExact(3, 10));
        System.out.println("Math.subtractExact(10L, 3L)         -> " + Math.subtractExact(10L, 3L));
        System.out.println("Math.subtractExact(Integer.MIN_VALUE, Integer.MIN_VALUE) -> " + Math.subtractExact(Integer.MIN_VALUE, Integer.MIN_VALUE));

        section("subtractExact-overflow");
        try {
            Math.subtractExact(Integer.MIN_VALUE, 1);
        } catch (ArithmeticException ex) {
            System.out.println("subtractExact(Integer.MIN_VALUE, 1) -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }
        try {
            Math.subtractExact(Integer.MAX_VALUE, -1);
        } catch (ArithmeticException ex) {
            System.out.println("subtractExact(Integer.MAX_VALUE, -1) -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }
        try {
            Math.subtractExact(Long.MIN_VALUE, 1L);
        } catch (ArithmeticException ex) {
            System.out.println("subtractExact(Long.MIN_VALUE, 1L) -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }
    }
}
