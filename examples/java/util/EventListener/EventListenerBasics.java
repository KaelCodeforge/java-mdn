import java.util.ArrayList;
import java.util.EventListener;
import java.util.List;

/**
 * EventListener 类页示例：标记接口的继承、注册与分发。
 */
public class EventListenerBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 所有监听器接口都应继承 EventListener */
    interface MessageListener extends EventListener {
        void onMessage(String message);
    }

    /** 事件源：只按 EventListener 类型保存监听器，分发时再判断具体类型 */
    static class MessageBox {
        private final List<EventListener> listeners = new ArrayList<EventListener>();

        void register(EventListener listener) {
            listeners.add(listener);
        }

        void publish(String message) {
            for (EventListener listener : listeners) {
                if (listener instanceof MessageListener) {
                    ((MessageListener) listener).onMessage(message);
                }
            }
        }

        int size() {
            return listeners.size();
        }
    }

    public static void main(String[] args) {
        section("EventListener-class");
        System.out.println("EventListener 是接口 -> " + EventListener.class.isInterface());
        System.out.println("自身声明的方法数 -> " + EventListener.class.getDeclaredMethods().length);
        System.out.println("MessageListener 继承 EventListener -> "
                + EventListener.class.isAssignableFrom(MessageListener.class));

        section("EventListener-register");
        final StringBuilder received = new StringBuilder();
        MessageListener listener = new MessageListener() {
            public void onMessage(String message) {
                received.append(message);
            }
        };
        MessageBox box = new MessageBox();
        box.register(listener);
        System.out.println("已注册监听器数量 -> " + box.size());
        box.publish("hello");
        System.out.println("监听器收到 -> " + received.toString());
        System.out.println("监听器是 EventListener -> " + (listener instanceof EventListener));

        section("EventListener-typed-container");
        List<EventListener> listeners = new ArrayList<EventListener>();
        listeners.add(listener);
        EventListener asEvent = listeners.get(0);
        System.out.println("从容器取出后仍是同一个对象 -> " + (asEvent == listener));
        System.out.println("可转型回 MessageListener -> " + (asEvent instanceof MessageListener));
        ((MessageListener) asEvent).onMessage("!");
        System.out.println("再次收到 -> " + received.toString());

        section("EventListener-plain-tag");
        EventListener plain = new EventListener() {
        };
        MessageBox plainBox = new MessageBox();
        plainBox.register(plain);
        plainBox.publish("ignored");
        System.out.println("纯标记监听器也被保存 -> " + (plainBox.size() == 1));
        System.out.println("分发时被跳过，收到内容不变 -> " + received.toString());
        try {
            ((MessageListener) plain).onMessage("boom");
        } catch (ClassCastException e) {
            System.out.println("不是 MessageListener 时强转失败 -> " + e.getClass().getSimpleName());
        }
    }
}
