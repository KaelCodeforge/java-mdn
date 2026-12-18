import java.util.EventListener;
import java.util.EventListenerProxy;

/** EventListenerProxy 的成员示例：类用法、构造器与 getListener */
public class EventListenerProxyBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 一个普通的监听器接口 */
    interface GreetingListener extends EventListener {
        String greet(String who);
    }

    /** 子类负责保存附加参数（language），并把它和监听器一起包装 */
    static class GreetingListenerProxy extends EventListenerProxy<GreetingListener> {
        private final String language;

        GreetingListenerProxy(String language, GreetingListener listener) {
            super(listener);
            this.language = language;
        }

        String getLanguage() {
            return language;
        }
    }

    public static void main(String[] args) {
        section("EventListenerProxy-class");
        final GreetingListener target = new GreetingListener() {
            public String greet(String who) {
                return "你好，" + who;
            }
        };
        EventListener registered = new GreetingListenerProxy("zh", target);
        System.out.println("proxy 是 EventListener: " + (registered instanceof EventListener));
        System.out.println("proxy 是 EventListenerProxy: " + (registered instanceof EventListenerProxy));
        if (registered instanceof GreetingListenerProxy) {
            GreetingListenerProxy named = (GreetingListenerProxy) registered;
            System.out.println("附加参数 language: " + named.getLanguage());
            System.out.println("调用被包装的监听器: " + named.getListener().greet("小明"));
        }

        section("EventListenerProxy-ctor");
        final GreetingListener ctorTarget = new GreetingListener() {
            public String greet(String who) {
                return "Hello, " + who;
            }
        };
        EventListenerProxy<GreetingListener> proxy = new GreetingListenerProxy("en", ctorTarget);
        System.out.println("构造后 getListener() 是传入的监听器: " + (proxy.getListener() == ctorTarget));
        System.out.println("附加参数: " + ((GreetingListenerProxy) proxy).getLanguage());

        section("getListener-basic");
        final GreetingListener getTarget = new GreetingListener() {
            public String greet(String who) {
                return "世界，" + who;
            }
        };
        GreetingListenerProxy p = new GreetingListenerProxy("zh", getTarget);
        GreetingListener got = p.getListener();
        System.out.println("返回构造时传入的同一引用: " + (got == getTarget));
        System.out.println("多次调用返回同一个对象: " + (p.getListener() == p.getListener()));
        System.out.println("直接用取出的监听器工作: " + got.greet("读者"));
    }
}
