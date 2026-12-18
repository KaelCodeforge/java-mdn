import java.util.Observable;
import java.util.Observer;

/** Observable 的成员示例：注册与删除观察者、变更标记、通知 */
@SuppressWarnings("deprecation")
public class ObservableOps {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 暴露受保护的 setChanged / clearChanged，便于演示 */
    static class Counter extends Observable {
        private int value;

        void markChanged() {
            setChanged();
        }

        void clearChangedDirectly() {
            clearChanged();
        }

        void increment() {
            value++;
            setChanged();
        }

        int value() {
            return value;
        }
    }

    static class Recorder implements Observer {
        final String name;
        final StringBuilder log = new StringBuilder();

        Recorder(String name) {
            this.name = name;
        }

        @Override
        public void update(Observable source, Object argument) {
            log.append('[').append(argument).append(']');
        }
    }

    public static void main(String[] args) {
        section("overview");
        Counter counter = new Counter();
        Recorder first = new Recorder("first");
        Recorder second = new Recorder("second");
        counter.addObserver(first);
        counter.addObserver(second);
        counter.increment();
        counter.notifyObservers("value=" + counter.value());
        System.out.println("value=" + counter.value() + "，观察者数=" + counter.countObservers());
        System.out.println("first 收到: " + first.log);
        System.out.println("second 收到: " + second.log);
        System.out.println("通知后 hasChanged: " + counter.hasChanged());
        counter.increment();
        counter.notifyObservers();
        System.out.println("无参通知后 first 收到: " + first.log);

        section("constructor-empty");
        Observable empty = new Observable();
        System.out.println("初始观察者数: " + empty.countObservers());
        System.out.println("初始 hasChanged: " + empty.hasChanged());

        section("add-observer");
        Counter addCounter = new Counter();
        Recorder firstObserver = new Recorder("first");
        Recorder secondObserver = new Recorder("second");
        addCounter.addObserver(firstObserver);
        addCounter.addObserver(secondObserver);
        System.out.println("添加两个后观察者数: " + addCounter.countObservers());
        addCounter.addObserver(firstObserver);
        System.out.println("重复添加同一实例后仍为: " + addCounter.countObservers());
        try {
            addCounter.addObserver(null);
        } catch (NullPointerException e) {
            System.out.println("addObserver(null) 抛 " + e.getClass().getSimpleName());
        }

        section("clear-changed");
        Counter clearCounter = new Counter();
        System.out.println("初始: " + clearCounter.hasChanged());
        clearCounter.markChanged();
        System.out.println("setChanged 后: " + clearCounter.hasChanged());
        clearCounter.clearChangedDirectly();
        System.out.println("clearChanged 后: " + clearCounter.hasChanged());

        section("count-observers");
        Counter countCounter = new Counter();
        System.out.println("空: " + countCounter.countObservers());
        Recorder one = new Recorder("one");
        countCounter.addObserver(one);
        System.out.println("加一个: " + countCounter.countObservers());
        countCounter.addObserver(new Recorder("two"));
        System.out.println("加两个: " + countCounter.countObservers());
        countCounter.deleteObserver(one);
        System.out.println("删一个: " + countCounter.countObservers());

        section("delete-observer");
        Counter deleteCounter = new Counter();
        Recorder observer = new Recorder("o");
        deleteCounter.addObserver(observer);
        deleteCounter.deleteObserver(observer);
        System.out.println("删除已注册的观察者后: " + deleteCounter.countObservers());
        deleteCounter.addObserver(observer);
        deleteCounter.deleteObserver(null);
        System.out.println("deleteObserver(null) 无效果，仍为: " + deleteCounter.countObservers());
        deleteCounter.deleteObserver(new Recorder("未注册"));
        System.out.println("删除未注册的观察者后: " + deleteCounter.countObservers());

        section("delete-observers");
        Counter clearAllCounter = new Counter();
        clearAllCounter.addObserver(new Recorder("a"));
        clearAllCounter.addObserver(new Recorder("b"));
        System.out.println("清空前: " + clearAllCounter.countObservers());
        clearAllCounter.deleteObservers();
        System.out.println("清空后: " + clearAllCounter.countObservers());

        section("has-changed");
        Counter changedCounter = new Counter();
        System.out.println("初始: " + changedCounter.hasChanged());
        changedCounter.markChanged();
        System.out.println("setChanged 后: " + changedCounter.hasChanged());
        changedCounter.notifyObservers();
        System.out.println("notifyObservers 后（自动清标记）: " + changedCounter.hasChanged());
        changedCounter.markChanged();
        changedCounter.clearChangedDirectly();
        System.out.println("clearChanged 后: " + changedCounter.hasChanged());

        section("notify-observers-no-arg");
        Counter noArgCounter = new Counter();
        Recorder noArgRecorder = new Recorder("recorder");
        noArgCounter.addObserver(noArgRecorder);
        noArgCounter.increment();
        noArgCounter.clearChangedDirectly();
        noArgCounter.notifyObservers();
        System.out.println("未 setChanged 时通知，收到: " + noArgRecorder.log);
        noArgCounter.increment();
        noArgCounter.notifyObservers();
        System.out.println("setChanged 后无参通知，收到: " + noArgRecorder.log);
        System.out.println("通知后 hasChanged: " + noArgCounter.hasChanged());

        section("notify-observers-arg");
        Counter argCounter = new Counter();
        Recorder r1 = new Recorder("r1");
        Recorder r2 = new Recorder("r2");
        argCounter.addObserver(r1);
        argCounter.addObserver(r2);
        argCounter.increment();
        argCounter.notifyObservers("新值=" + argCounter.value());
        System.out.println("r1 收到: " + r1.log);
        System.out.println("r2 收到: " + r2.log);
        System.out.println("hasChanged 已自动清为: " + argCounter.hasChanged());

        section("set-changed");
        Counter setCounter = new Counter();
        System.out.println("变更前: " + setCounter.hasChanged());
        setCounter.markChanged();
        System.out.println("setChanged 后: " + setCounter.hasChanged());
        setCounter.notifyObservers();
        System.out.println("notifyObservers 后清为: " + setCounter.hasChanged());
    }
}
