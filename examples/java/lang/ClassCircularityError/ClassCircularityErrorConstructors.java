/**
 * ClassCircularityError 的构造器示例。
 */
public class ClassCircularityErrorConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        ClassCircularityError noArg = new ClassCircularityError();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        ClassCircularityError withMessage = new ClassCircularityError("父类层次出现循环");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-null-message");
        ClassCircularityError nullMessage = new ClassCircularityError((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());

        section("constructors-throw");
        try {
            throw new ClassCircularityError("模拟虚拟机抛出的错误");
        } catch (LinkageError e) {
            System.out.println("按 LinkageError 捕获 -> " + e.getClass().getName());
        }
    }
}
