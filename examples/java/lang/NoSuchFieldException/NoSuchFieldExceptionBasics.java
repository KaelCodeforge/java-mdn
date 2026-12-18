import java.lang.reflect.Field;

/**
 * NoSuchFieldException 类页示例：反射查找字段失败时抛出。
 */
public class NoSuchFieldExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class Account {
        private int balance;
        public String owner = "Alice";
    }

    public static void main(String[] args) throws Exception {
        section("reflection-get-declared-field");
        Field declared = Account.class.getDeclaredField("balance");
        System.out.println("getDeclaredField 找到私有字段 -> " + declared.getName());
        System.out.println("字段类型 -> " + declared.getType().getSimpleName());

        section("reflection-get-public-field");
        Field publicField = Account.class.getField("owner");
        System.out.println("getField 找到公有字段 -> " + publicField.getName());

        section("missing-declared-field");
        try {
            Account.class.getDeclaredField("missing");
        } catch (NoSuchFieldException e) {
            System.out.println("getDeclaredField 找不到 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }

        section("get-field-only-public");
        try {
            Account.class.getField("balance");
        } catch (NoSuchFieldException e) {
            System.out.println("getField 查私有字段 -> " + e.getClass().getSimpleName());
            System.out.println("消息 -> " + e.getMessage());
        }

        section("catch-as-reflective-operation-exception");
        try {
            Account.class.getDeclaredField("noSuchField");
        } catch (ReflectiveOperationException e) {
            System.out.println("按 ReflectiveOperationException 捕获 -> " + e.getClass().getName());
            System.out.println("是受检异常 -> " + (e instanceof Exception));
        }
    }
}
