import java.util.concurrent.atomic.AtomicInteger;

/** ThreadLocal 的用法：每线程独立的变量副本、初始值、移除与线程隔离 */
public class ThreadLocalBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static void runThread(String name, Runnable task) {
        Thread thread = new Thread(task, name);
        thread.start();
        try {
            thread.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        section("class-basics");
        ThreadLocal<String> user = ThreadLocal.withInitial(() -> "匿名");
        user.set("主线程用户");
        System.out.println("主线程读取: " + user.get());
        runThread("worker", () -> System.out.println("子线程读取: " + user.get()));
        System.out.println("主线程再读: " + user.get());

        section("constructor");
        ThreadLocal<String> plain = new ThreadLocal<String>();
        System.out.println("未赋值时 get: " + plain.get());
        plain.set("hello");
        System.out.println("set 之后 get: " + plain.get());
        System.out.println("另一个新实例互不影响: " + new ThreadLocal<String>().get());

        section("get");
        AtomicInteger created = new AtomicInteger();
        ThreadLocal<Integer> sequence = ThreadLocal.withInitial(created::incrementAndGet);
        System.out.println("第一次 get 触发初始化: " + sequence.get());
        System.out.println("第二次 get 不再初始化: " + sequence.get());
        System.out.println("初始化器调用次数: " + created.get());
        runThread("seq-worker", () -> {
            System.out.println("子线程第一次 get: " + sequence.get());
            System.out.println("子线程第二次 get: " + sequence.get());
        });
        System.out.println("子线程用完后主线程仍为: " + sequence.get());

        section("initialValue");
        AtomicInteger inits = new AtomicInteger();
        ThreadLocal<String> custom = new ThreadLocal<String>() {
            @Override
            protected String initialValue() {
                return "初始化#" + inits.incrementAndGet();
            }
        };
        System.out.println("默认子类的首次 get: " + custom.get());
        System.out.println("再次 get 不重算: " + custom.get());
        System.out.println("initialValue 调用次数: " + inits.get());
        System.out.println("默认实现返回: " + new ThreadLocal<Object>().get());
        ThreadLocal<String> preset = new ThreadLocal<String>() {
            @Override
            protected String initialValue() {
                return "不该被调用";
            }
        };
        preset.set("先设置");
        System.out.println("先 set 再 get 不会调用 initialValue: " + preset.get());

        section("remove");
        AtomicInteger sessions = new AtomicInteger();
        ThreadLocal<String> session = ThreadLocal.withInitial(() -> "会话#" + sessions.incrementAndGet());
        System.out.println("初始: " + session.get());
        session.set("修改后的会话");
        System.out.println("修改后: " + session.get());
        runThread("other", () -> System.out.println("其他线程看到: " + session.get()));
        session.remove();
        System.out.println("remove 之后重新初始化: " + session.get());
        runThread("remove-worker", () -> {
            session.set("子线程值");
            session.remove();
            System.out.println("子线程 remove 后重新 get: " + session.get());
        });
        System.out.println("主线程仍是: " + session.get() + "，初始化次数: " + sessions.get());

        section("set");
        AtomicInteger supplierCalls = new AtomicInteger();
        ThreadLocal<String> holder = ThreadLocal.withInitial(() -> {
            supplierCalls.incrementAndGet();
            return "默认值";
        });
        holder.set("主线程写入");
        System.out.println("主线程: " + holder.get() + "，初始化器调用 " + supplierCalls.get() + " 次");
        runThread("set-worker", () -> {
            System.out.println("子线程未 set 前: " + holder.get());
            holder.set("子线程写入");
            System.out.println("子线程 set 后: " + holder.get());
        });
        System.out.println("主线程未受影响: " + holder.get());
        holder.set(null);
        System.out.println("set(null) 后 get: " + holder.get());

        section("withInitial");
        AtomicInteger ids = new AtomicInteger();
        ThreadLocal<Integer> threadId = ThreadLocal.withInitial(ids::incrementAndGet);
        System.out.println("主线程编号: " + threadId.get() + " / " + threadId.get());
        runThread("id-worker", () -> System.out.println("子线程编号: " + threadId.get() + " / " + threadId.get()));
        System.out.println("已分配编号数: " + ids.get());
        try {
            ThreadLocal.<String>withInitial(null);
        } catch (NullPointerException e) {
            System.out.println("supplier 为 null: " + e.getClass().getSimpleName());
        }
    }
}
