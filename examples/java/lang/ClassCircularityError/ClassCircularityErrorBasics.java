/**
 * ClassCircularityError 类页示例。
 */
public class ClassCircularityErrorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("hierarchy");
        ClassCircularityError noArg = new ClassCircularityError();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("是 LinkageError -> " + (noArg instanceof LinkageError));
        System.out.println("是 Error -> " + (noArg instanceof Error));
        Object asObject = noArg;
        System.out.println("是 Exception -> " + (asObject instanceof Exception));

        section("throw-and-catch");
        try {
            throw new ClassCircularityError("加载类时检测到父类层次出现循环");
        } catch (Error e) {
            System.out.println("按 Error 捕获 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }

        section("not-caught-by-exception");
        boolean caughtByException = false;
        try {
            try {
                throw new ClassCircularityError("循环继承");
            } catch (Exception e) {
                caughtByException = true;
            }
        } catch (ClassCircularityError e) {
            System.out.println("catch (Exception) 接得住吗 -> " + caughtByException);
            System.out.println("按 ClassCircularityError 捕获 -> " + e.getClass().getSimpleName());
        }
    }
}
