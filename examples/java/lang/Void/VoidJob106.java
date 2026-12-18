import java.lang.reflect.Method;
import java.util.concurrent.Callable;

/**
 * Void 类页示例。
 */
public class VoidJob106 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {
        section("void-type");
        System.out.println("Void.TYPE == void.class -> " + (Void.TYPE == void.class));
        System.out.println("Void.TYPE.getName() -> " + Void.TYPE.getName());
        System.out.println("Void.TYPE.isPrimitive() -> " + Void.TYPE.isPrimitive());
        System.out.println("Void.TYPE == Void.class -> " + (Void.TYPE == Void.class));

        section("class-object");
        System.out.println("Void.class.getName() -> " + Void.class.getName());
        System.out.println("Void.class.isPrimitive() -> " + Void.class.isPrimitive());
        System.out.println("Void.class.getSimpleName() -> " + Void.class.getSimpleName());

        section("reflection-return-type");
        Method run = Runnable.class.getMethod("run");
        System.out.println("Runnable.run 返回类型 -> " + run.getReturnType());
        System.out.println("返回类型 == Void.TYPE -> " + (run.getReturnType() == Void.TYPE));

        section("generic-placeholder");
        Callable<Void> task = new Callable<Void>() {
            public Void call() {
                return null;
            }
        };
        System.out.println("Callable<Void>.call() -> " + task.call());

        section("no-public-constructor");
        System.out.println("公开构造器个数 -> " + Void.class.getConstructors().length);
        System.out.println("声明的构造器个数 -> " + Void.class.getDeclaredConstructors().length);
    }
}
