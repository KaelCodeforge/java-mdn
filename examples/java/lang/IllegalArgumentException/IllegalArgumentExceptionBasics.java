/**
 * IllegalArgumentException 的入参校验与标准库用法示例。
 */
public class IllegalArgumentExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("validate-argument");
        int age = -1;
        try {
            if (age < 0) {
                throw new IllegalArgumentException("age 必须大于等于 0，实际为 " + age);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("捕获 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        section("standard-library");
        try {
            Integer.parseInt("abc");
        } catch (IllegalArgumentException e) {
            System.out.println("parseInt(\"abc\") 抛出 -> " + e.getClass().getName());
            System.out.println("按 IllegalArgumentException 捕获 -> " + (e instanceof IllegalArgumentException));
        }

        section("vs-illegal-state");
        IllegalArgumentException argError = new IllegalArgumentException("参数值域不对");
        IllegalStateException stateError = new IllegalStateException("状态不对");
        System.out.println("两者都是 RuntimeException -> "
                + (argError instanceof RuntimeException && stateError instanceof RuntimeException));
        RuntimeException runtimeArg = argError;
        System.out.println("IllegalArgumentException 不是 IllegalStateException -> "
                + !(runtimeArg instanceof IllegalStateException));
    }
}
