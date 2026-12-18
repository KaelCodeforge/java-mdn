/**
 * AssertionError 的九个构造器示例。
 */
public class AssertionErrorConstructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        AssertionError noArg = new AssertionError();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-object");
        AssertionError fromString = new AssertionError((Object) "断言失败：x 必须为正数");
        System.out.println("getMessage() -> " + fromString.getMessage());
        AssertionError fromNull = new AssertionError((Object) null);
        System.out.println("对象为 null 时 getMessage() -> " + fromNull.getMessage());
        System.out.println("对象为 null 时 getCause() -> " + fromNull.getCause());

        section("constructors-primitives");
        System.out.println("boolean -> " + new AssertionError(true).getMessage());
        System.out.println("char    -> " + new AssertionError('x').getMessage());
        System.out.println("int     -> " + new AssertionError(42).getMessage());
        System.out.println("long    -> " + new AssertionError(42L).getMessage());
        System.out.println("float   -> " + new AssertionError(1.5f).getMessage());
        System.out.println("double  -> " + new AssertionError(2.5d).getMessage());

        section("constructors-object-throwable");
        IllegalStateException root = new IllegalStateException("底层失败");
        AssertionError withThrowable = new AssertionError((Object) root);
        System.out.println("getMessage() -> " + withThrowable.getMessage());
        System.out.println("getCause() == root -> " + (withThrowable.getCause() == root));

        section("constructors-message-cause");
        AssertionError withCause = new AssertionError("断言失败", root);
        System.out.println("getMessage() -> " + withCause.getMessage());
        System.out.println("getCause() == root -> " + (withCause.getCause() == root));
        AssertionError nulls = new AssertionError(null, null);
        System.out.println("都为 null 时 getMessage() -> " + nulls.getMessage());
        System.out.println("都为 null 时 getCause() -> " + nulls.getCause());
    }
}
