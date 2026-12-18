/**
 * IllegalAccessException 在反射访问私有成员时的示例。
 */
public class IllegalAccessExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {
        section("reflect-private-field");
        class Vault {
            private String secret = "top-secret";
        }
        Vault vault = new Vault();
        try {
            Vault.class.getDeclaredField("secret").get(vault);
        } catch (IllegalAccessException e) {
            System.out.println("未 setAccessible 读取私有字段 -> " + e.getClass().getName());
        }

        section("set-accessible-read");
        class Vault2 {
            private String secret = "top-secret";
        }
        Vault2 vault2 = new Vault2();
        java.lang.reflect.Field field = Vault2.class.getDeclaredField("secret");
        field.setAccessible(true);
        System.out.println("setAccessible(true) 之后 -> " + field.get(vault2));

        section("reflect-private-constructor");
        class Vault3 {
            private Vault3() {
            }
        }
        try {
            Vault3.class.getDeclaredConstructor().newInstance();
        } catch (IllegalAccessException e) {
            System.out.println("未 setAccessible 调用私有构造器 -> " + e.getClass().getName());
        } catch (ReflectiveOperationException e) {
            System.out.println("其它反射异常 -> " + e.getClass().getName());
        }

        section("catch-as-reflective-operation-exception");
        class Vault4 {
            private String secret = "top-secret";
        }
        Vault4 vault4 = new Vault4();
        try {
            Vault4.class.getDeclaredField("secret").get(vault4);
        } catch (ReflectiveOperationException e) {
            System.out.println("按 ReflectiveOperationException 捕获 -> " + e.getClass().getName());
            System.out.println("是受检异常 -> " + (e instanceof Exception));
        }
    }
}
