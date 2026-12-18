import java.util.HashMap;
import java.util.Map;

/** ClassValue：按 Class 惰性计算并缓存值、computeValue、get、remove */
public class ClassValueBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class NameLength extends ClassValue<Integer> {
        final Map<Class<?>, Integer> calls = new HashMap<Class<?>, Integer>();

        @Override
        protected Integer computeValue(Class<?> type) {
            Integer n = calls.get(type);
            calls.put(type, n == null ? 1 : n + 1);
            return type.getName().length();
        }

        int callsFor(Class<?> type) {
            Integer n = calls.get(type);
            return n == null ? 0 : n;
        }
    }

    static class Flaky extends ClassValue<String> {
        int calls;

        @Override
        protected String computeValue(Class<?> type) {
            calls++;
            if (calls == 1) {
                throw new IllegalStateException("首次计算失败");
            }
            return "retry:" + type.getSimpleName();
        }
    }

    public static void main(String[] args) {
        section("class-basics");
        NameLength lengths = new NameLength();
        System.out.println("String 的值: " + lengths.get(String.class));
        System.out.println("Integer 的值: " + lengths.get(Integer.class));
        System.out.println("再次 get String: " + lengths.get(String.class) + "，String 计算次数: " + lengths.callsFor(String.class));
        System.out.println("Integer 计算次数: " + lengths.callsFor(Integer.class));
        System.out.println("每个 Class 各自缓存一份值: " + (lengths.get(String.class) != lengths.get(Integer.class)));

        section("constructor-basic");
        ClassValue<String> anonymous = new ClassValue<String>() {
            @Override
            protected String computeValue(Class<?> type) {
                return "value-of-" + type.getSimpleName();
            }
        };
        System.out.println("匿名子类 get(String): " + anonymous.get(String.class));
        System.out.println("匿名子类 get(Integer): " + anonymous.get(Integer.class));
        System.out.println("再次取 String: " + anonymous.get(String.class));

        section("computeValue-basic");
        NameLength cv = new NameLength();
        System.out.println("String.class.getName(): " + String.class.getName() + "，长度 " + cv.get(String.class));
        System.out.println("int.class.getName(): " + int.class.getName() + "，长度 " + cv.get(int.class));
        System.out.println("void.class.getName(): " + void.class.getName() + "，长度 " + cv.get(void.class));
        System.out.println("Map.class.getName(): " + Map.class.getName() + "，长度 " + cv.get(Map.class));
        System.out.println("String 的 computeValue 调用次数: " + cv.callsFor(String.class));

        section("computeValue-throws");
        Flaky flaky = new Flaky();
        try {
            flaky.get(String.class);
        } catch (IllegalStateException e) {
            System.out.println("computeValue 抛异常，get 原样传出: " + e.getClass().getSimpleName() + ": " + e.getMessage() + "，计算次数 " + flaky.calls);
        }
        System.out.println("未记录值时再次 get 会重新计算: " + flaky.get(String.class) + "，计算次数 " + flaky.calls);
        System.out.println("成功后被缓存: " + flaky.get(String.class) + "，计算次数 " + flaky.calls);

        section("get-basic");
        NameLength cache = new NameLength();
        int first = cache.get(String.class);
        int second = cache.get(String.class);
        System.out.println("第一次 get: " + first + "，第二次 get: " + second + "，计算次数: " + cache.callsFor(String.class));

        section("get-types");
        NameLength types = new NameLength();
        System.out.println("类 String.class: " + types.get(String.class));
        System.out.println("接口 Runnable.class: " + types.get(Runnable.class));
        System.out.println("基本类型 int.class: " + types.get(int.class));
        System.out.println("void.class: " + types.get(void.class));
        System.out.println("数组类型 String[].class: " + types.get(String[].class));
        System.out.println("getName 对照: Runnable=" + Runnable.class.getName().length()
                + ", String[]=" + String[].class.getName().length());

        section("get-null");
        NameLength nonNull = new NameLength();
        try {
            nonNull.get(null);
        } catch (NullPointerException e) {
            System.out.println("get(null) 抛出: " + e.getClass().getSimpleName());
        }

        section("remove-basic");
        NameLength removable = new NameLength();
        System.out.println("首次 get: " + removable.get(String.class) + "，计算次数 " + removable.callsFor(String.class));
        removable.remove(String.class);
        System.out.println("remove 后再 get: " + removable.get(String.class) + "，计算次数 " + removable.callsFor(String.class));
        System.out.println("再次 get 使用新缓存: " + removable.get(String.class) + "，计算次数 " + removable.callsFor(String.class));

        section("remove-uninitialized");
        NameLength untouched = new NameLength();
        untouched.remove(String.class);
        System.out.println("移除尚未计算的 Class 不触发 computeValue，计算次数: " + untouched.callsFor(String.class));
        System.out.println("之后 get: " + untouched.get(String.class) + "，计算次数 " + untouched.callsFor(String.class));

        section("remove-null");
        NameLength nonNullRemove = new NameLength();
        try {
            nonNullRemove.remove(null);
        } catch (NullPointerException e) {
            System.out.println("remove(null) 抛出: " + e.getClass().getSimpleName());
        }
    }
}
