import java.lang.InheritableThreadLocal;

/** InheritableThreadLocal 的成员示例：类用法、构造器与 childValue */
public class InheritableThreadLocalBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 覆盖默认实现，对外暴露 protected 的 childValue 以便直接观察默认行为 */
    static class ExposedInheritable<T> extends InheritableThreadLocal<T> {
        T peekChildValue(T parentValue) {
            return childValue(parentValue);
        }
    }

    /** 覆盖 childValue：在子线程继承时把父线程的值加工一下 */
    static class PrefixedInheritable extends InheritableThreadLocal<String> {
        @Override
        protected String childValue(String value) {
            return value == null ? null : "child:" + value;
        }
    }

    public static void main(String[] args) throws Exception {
        section("InheritableThreadLocal-class");
        final InheritableThreadLocal<String> userId = new InheritableThreadLocal<String>();
        userId.set("user-42");
        Thread child = new Thread(new Runnable() {
            public void run() {
                System.out.println("子线程继承到: " + userId.get());
            }
        });
        child.start();
        child.join();
        System.out.println("父线程的值: " + userId.get());
        userId.set("user-99");
        Thread child2 = new Thread(new Runnable() {
            public void run() {
                System.out.println("新建子线程继承到更新后的值: " + userId.get());
            }
        });
        child2.start();
        child2.join();

        section("InheritableThreadLocal-ctor");
        InheritableThreadLocal<String> ctor = new InheritableThreadLocal<String>();
        System.out.println("set 之前 get(): " + ctor.get());
        ctor.set("trace-001");
        System.out.println("set 之后 get(): " + ctor.get());
        ctor.remove();
        System.out.println("remove 之后 get(): " + ctor.get());

        section("childValue-default");
        ExposedInheritable<StringBuilder> exposed = new ExposedInheritable<StringBuilder>();
        StringBuilder parentBuffer = new StringBuilder("x");
        System.out.println("默认实现原样返回参数（同一引用）: " + (exposed.peekChildValue(parentBuffer) == parentBuffer));
        final InheritableThreadLocal<String> inherited = new InheritableThreadLocal<String>();
        inherited.set("parent-value");
        Thread t = new Thread(new Runnable() {
            public void run() {
                System.out.println("默认 childValue 原样传给子线程: " + inherited.get());
            }
        });
        t.start();
        t.join();

        section("childValue-override");
        final PrefixedInheritable prefixed = new PrefixedInheritable();
        prefixed.set("ctx-7");
        Thread t2 = new Thread(new Runnable() {
            public void run() {
                System.out.println("子线程拿到转换后的值: " + prefixed.get());
            }
        });
        t2.start();
        t2.join();
        System.out.println("父线程的值不受 childValue 影响: " + prefixed.get());
    }
}
