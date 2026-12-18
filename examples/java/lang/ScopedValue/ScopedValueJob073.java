// @require-jdk 24
// @enable-preview
import java.util.NoSuchElementException;

/** ScopedValue 的成员示例：newInstance、where、isBound、get、orElse、orElseThrow、hashCode 与嵌套类型 Carrier、CallableOp */
public class ScopedValueJob073 {

    static final ScopedValue<String> NAME = ScopedValue.newInstance();

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static String greet() {
        return "hello " + NAME.get();
    }

    public static void main(String[] args) {
        section("newInstance");
        ScopedValue<String> fresh = ScopedValue.newInstance();
        System.out.println("新实例类名 -> " + fresh.getClass().getName());
        System.out.println("新实例当前线程未绑定 -> " + !fresh.isBound());
        System.out.println("每次调用得到独立对象 -> " + (fresh != ScopedValue.<String>newInstance()));

        section("where");
        ScopedValue.where(NAME, "duke").run(() -> System.out.println("绑定后 get -> " + NAME.get()));
        System.out.println("run 结束后恢复未绑定 -> " + !NAME.isBound());
        ScopedValue.where(NAME, null).run(() -> System.out.println("value 为 null 也可以绑定 -> " + NAME.isBound()));

        section("isBound");
        System.out.println("作用域外 -> " + NAME.isBound());
        ScopedValue.where(NAME, "duke").run(() -> {
            System.out.println("作用域内 -> " + NAME.isBound());
            ScopedValue.where(NAME, "duchess").run(() -> System.out.println("嵌套作用域内 -> " + NAME.isBound()));
            System.out.println("嵌套结束后仍绑定 -> " + NAME.isBound());
        });

        section("get");
        ScopedValue.where(NAME, "duke").run(() -> System.out.println("get -> " + greet()));
        try {
            NAME.get();
        } catch (NoSuchElementException ex) {
            System.out.println("未绑定调用 get -> " + ex.getClass().getSimpleName());
        }

        section("orElse");
        System.out.println("未绑定 -> " + NAME.orElse("guest"));
        ScopedValue.where(NAME, "duke").run(() -> System.out.println("已绑定 -> " + NAME.orElse("guest")));
        ScopedValue.where(NAME, null).run(() -> System.out.println("绑定到 null -> " + NAME.orElse("guest")));

        section("orElseThrow");
        ScopedValue.where(NAME, "duke").run(() -> System.out.println("已绑定 -> " + NAME.orElseThrow(() -> new IllegalStateException("missing"))));
        try {
            NAME.orElseThrow(() -> new IllegalStateException("missing"));
        } catch (IllegalStateException ex) {
            System.out.println("未绑定 -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
        }

        section("hashCode");
        ScopedValue<String> h = ScopedValue.newInstance();
        int before = h.hashCode();
        ScopedValue.where(h, "v").run(() -> System.out.println("绑定前后哈希码不变 -> " + (before == h.hashCode())));
        System.out.println("重复调用结果稳定 -> " + (h.hashCode() == h.hashCode()));

        section("Carrier");
        ScopedValue<String> K1 = ScopedValue.newInstance();
        ScopedValue<Integer> K2 = ScopedValue.newInstance();
        ScopedValue.Carrier carrier = ScopedValue.where(K1, "v1").where(K2, 2);
        System.out.println("Carrier.get(K1) -> " + carrier.get(K1));
        System.out.println("Carrier.get(K2) -> " + carrier.get(K2));
        try {
            carrier.get(NAME);
        } catch (NoSuchElementException ex) {
            System.out.println("未映射的 key -> " + ex.getClass().getSimpleName());
        }
        carrier.run(() -> System.out.println("run 内 K1=" + K1.get() + ", K2=" + K2.get()));
        String called = carrier.call(() -> K1.get() + "-" + K2.get());
        System.out.println("call 返回 -> " + called);
        System.out.println("run 结束后 K1 未绑定 -> " + !K1.isBound());

        section("CallableOp");
        ScopedValue.CallableOp<String, RuntimeException> op = () -> "op:" + NAME.get();
        String result = ScopedValue.where(NAME, "duke").call(op);
        System.out.println("CallableOp 结果 -> " + result);
        try {
            ScopedValue.where(NAME, "duke").call(() -> {
                throw new IllegalArgumentException("boom");
            });
        } catch (IllegalArgumentException ex) {
            System.out.println("操作抛出的异常原样传播 -> " + ex.getMessage());
        }
    }
}
