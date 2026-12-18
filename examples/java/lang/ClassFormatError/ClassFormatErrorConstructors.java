/**
 * ClassFormatError 的构造器示例。
 */
public class ClassFormatErrorConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        ClassFormatError noArg = new ClassFormatError();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        ClassFormatError withMessage = new ClassFormatError("不支持的 class 文件版本");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-null-message");
        ClassFormatError nullMessage = new ClassFormatError((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());

        section("constructors-throw");
        try {
            throw new ClassFormatError("模拟读 class 文件失败");
        } catch (LinkageError e) {
            System.out.println("按 LinkageError 捕获 -> " + e.getClass().getName());
        }
    }
}
