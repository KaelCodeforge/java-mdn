/**
 * UnsupportedClassVersionError 的构造器示例。
 */
public class UnsupportedClassVersionErrorConstructorsJob106 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        UnsupportedClassVersionError noArg = new UnsupportedClassVersionError();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        UnsupportedClassVersionError withMessage =
                new UnsupportedClassVersionError("Unsupported major.minor version 99.0");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-null-message");
        UnsupportedClassVersionError nullMessage = new UnsupportedClassVersionError((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());

        section("constructors-throw");
        try {
            throw new UnsupportedClassVersionError("模拟读取高版本 class 文件");
        } catch (ClassFormatError e) {
            System.out.println("按 ClassFormatError 捕获 -> " + e.getClass().getName());
        }
    }
}
