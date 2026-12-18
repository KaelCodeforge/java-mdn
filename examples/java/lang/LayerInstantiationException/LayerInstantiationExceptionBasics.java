// @require-jdk 17
/**
 * LayerInstantiationException 类页与构造器页示例。
 */
public class LayerInstantiationExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("throw-and-catch");
        try {
            throw new LayerInstantiationException("无法创建模块层");
        } catch (LayerInstantiationException e) {
            System.out.println("捕获 -> " + e.getClass().getName());
            System.out.println("getMessage() -> " + e.getMessage());
            System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
        }

        section("hierarchy");
        System.out.println("是 RuntimeException -> " + RuntimeException.class.isAssignableFrom(LayerInstantiationException.class));
        System.out.println("是 Exception -> " + (Exception.class.isAssignableFrom(LayerInstantiationException.class)));
        System.out.println("是 Error -> " + (Error.class.isAssignableFrom(LayerInstantiationException.class)));

        section("wrap-cause");
        IllegalStateException root = new IllegalStateException("模块定义冲突");
        LayerInstantiationException wrapped = new LayerInstantiationException(root);
        System.out.println("getMessage() -> " + wrapped.getMessage());
        System.out.println("getCause() == root -> " + (wrapped.getCause() == root));

        section("constructors-no-arg");
        LayerInstantiationException noArg = new LayerInstantiationException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        LayerInstantiationException withMessage = new LayerInstantiationException("模块层创建失败");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("getCause()   -> " + withMessage.getCause());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-message-cause");
        IllegalArgumentException cause = new IllegalArgumentException("重复的模块名");
        LayerInstantiationException withBoth = new LayerInstantiationException("模块层创建失败", cause);
        System.out.println("getMessage() -> " + withBoth.getMessage());
        System.out.println("getCause() == cause -> " + (withBoth.getCause() == cause));
        System.out.println("toString() -> " + withBoth);

        section("constructors-cause");
        LayerInstantiationException causeOnly = new LayerInstantiationException(cause);
        System.out.println("getMessage() -> " + causeOnly.getMessage());
        System.out.println("getCause() == cause -> " + (causeOnly.getCause() == cause));

        section("constructors-null-values");
        LayerInstantiationException nullMessage = new LayerInstantiationException((String) null);
        System.out.println("message 为 null 时 getMessage() -> " + nullMessage.getMessage());
        LayerInstantiationException nullCause = new LayerInstantiationException(null, null);
        System.out.println("message 与 cause 都为 null 时 getMessage() -> " + nullCause.getMessage());
        System.out.println("message 与 cause 都为 null 时 getCause() -> " + nullCause.getCause());
    }
}
