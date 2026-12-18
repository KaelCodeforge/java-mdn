/**
 * StringIndexOutOfBoundsException 的基本用法示例。
 */
public class StringIndexOutOfBoundsExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("charAt-equals-length");
        String text = "abc";
        char atLength = '?';
        try {
            atLength = text.charAt(3);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("charAt(3) -> " + e.getClass().getName());
            System.out.println("是 IndexOutOfBoundsException -> "
                    + (e instanceof IndexOutOfBoundsException));
            System.out.println("getMessage() -> " + e.getMessage());
        }

        section("negative-index");
        String negativeText = "abc";
        char atNegative = '?';
        try {
            atNegative = negativeText.charAt(-1);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("charAt(-1) -> " + e.getClass().getSimpleName());
            System.out.println("getMessage() -> " + e.getMessage());
        }

        section("substring-out-of-range");
        String sliceText = "abc";
        String slice = null;
        try {
            slice = sliceText.substring(1, 4);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("substring(1, 4) -> " + e.getClass().getSimpleName());
            System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
        }

        section("valid-boundary");
        String validText = "abc";
        System.out.println("charAt(length - 1) -> " + validText.charAt(validText.length() - 1));
        System.out.println("substring(1, 3) -> " + validText.substring(1, 3));
    }
}
