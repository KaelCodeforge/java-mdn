/**
 * RuntimeException 类页示例。
 */
public class RuntimeExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static String classify(int age) {
        if (age < 0) {
            throw new RuntimeException("年龄不能为负数: " + age);
        }
        return age < 18 ? "未成年" : "成年";
    }

    public static void main(String[] args) {
        section("construct-and-catch");
        RuntimeException e = new RuntimeException("参数不合法");
        System.out.println("getMessage() -> " + e.getMessage());
        System.out.println("是 Exception -> " + (e instanceof Exception));
        System.out.println("是 Error      -> " + ((Object) e instanceof Error));

        section("unchecked-no-declaration");
        System.out.println("classify(20) -> " + classify(20));
        try {
            classify(-1);
        } catch (RuntimeException ex) {
            System.out.println("未声明 throws 也能抛出 -> " + ex.getClass().getName());
            System.out.println("消息 -> " + ex.getMessage());
        }

        section("catch-subclasses-as-runtime-exception");
        try {
            int zero = 0;
            int result = 10 / zero;
            System.out.println(result);
        } catch (RuntimeException ex) {
            System.out.println("整数除零 -> " + ex.getClass().getSimpleName());
        }
        try {
            Object obj = "text";
            Integer number = (Integer) obj;
            System.out.println(number);
        } catch (RuntimeException ex) {
            System.out.println("非法类型转换 -> " + ex.getClass().getSimpleName());
        }
        try {
            int[] arr = new int[2];
            arr[5] = 1;
        } catch (RuntimeException ex) {
            System.out.println("数组越界 -> " + ex.getClass().getSimpleName());
        }
        try {
            Integer.parseInt("abc");
        } catch (RuntimeException ex) {
            System.out.println("数字格式错误 -> " + ex.getClass().getSimpleName());
        }
        try {
            String s = null;
            System.out.println(s.length());
        } catch (RuntimeException ex) {
            System.out.println("空引用调用 -> " + ex.getClass().getSimpleName());
        }

        section("wrapping-cause");
        IllegalStateException root = new IllegalStateException("数据库连接已关闭");
        RuntimeException wrapped = new RuntimeException("保存失败", root);
        System.out.println("getMessage() -> " + wrapped.getMessage());
        System.out.println("cause 是原异常 -> " + (wrapped.getCause() == root));

        section("custom-runtime-exception");
        try {
            throw new ValidationException("字段 name 不能为空");
        } catch (RuntimeException ex) {
            System.out.println("自定义非受检异常 -> " + ex.getClass().getSimpleName());
            System.out.println("是 RuntimeException -> " + (ex instanceof RuntimeException));
            System.out.println("消息 -> " + ex.getMessage());
        }
    }
}

class ValidationException extends RuntimeException {
    ValidationException(String message) {
        super(message);
    }
}
