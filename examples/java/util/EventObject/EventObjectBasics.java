import java.util.EventObject;

/** EventObject 的成员示例：构造、getSource、source 字段与 toString */
public class EventObjectBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 常见用法：事件状态对象继承 EventObject，在构造器里把事件源交给父类 */
    static class ClickEvent extends EventObject {
        private final String button;

        ClickEvent(Object source, String button) {
            super(source);
            this.button = button;
        }

        String describe() {
            return "点击了按钮 " + button + "（事件源: " + source + "）";
        }
    }

    /** 在子类内部读取 protected 字段 source */
    static class PlainEvent extends EventObject {
        PlainEvent(Object source) {
            super(source);
        }

        Object readProtectedField() {
            return source;
        }
    }

    /** toString 用 getClass().getName()，子类会显示自己的类名 */
    static class HoverEvent extends EventObject {
        HoverEvent(Object source) {
            super(source);
        }
    }

    public static void main(String[] args) {
        section("EventObject-class");
        ClickEvent classClick = new ClickEvent("主窗口", "保存");
        System.out.println("事件源: " + classClick.getSource() + "，描述: " + classClick.describe());
        System.out.println("toString: " + classClick);
        Object classOrigin = classClick.getSource();
        System.out.println("getSource 返回构造时传入的同一个引用: " + (classOrigin == "主窗口"));
        System.out.println("ClickEvent 是 EventObject 的子类: " + (classClick instanceof EventObject));

        section("EventObject-ctor");
        Object ctorSource = "确认按钮";
        EventObject ctorEvent = new EventObject(ctorSource);
        System.out.println("构造成功，getSource 返回: " + ctorEvent.getSource());
        try {
            new EventObject(null);
        } catch (IllegalArgumentException e) {
            System.out.println("source 为 null 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        ClickEvent ctorClick = new ClickEvent("主窗口", "OK");
        System.out.println("子类构造器调用 super(source) 后: " + ctorClick.getSource());

        section("getSource-identity");
        Object srcOrigin = new Object() {
            public String toString() {
                return "自定义事件源";
            }
        };
        EventObject srcEvent = new EventObject(srcOrigin);
        System.out.println("getSource 返回事件源: " + srcEvent.getSource());
        System.out.println("返回的是同一个引用: " + (srcEvent.getSource() == srcOrigin));
        System.out.println("多次调用返回同一引用: " + (srcEvent.getSource() == srcEvent.getSource()));
        ClickEvent srcClick = new ClickEvent(srcOrigin, "保存");
        System.out.println("子类实例通过 getSource 取到同一个事件源: " + (srcClick.getSource() == srcOrigin));

        section("source-field");
        PlainEvent fieldEvent = new PlainEvent("保存按钮");
        Object viaField = fieldEvent.readProtectedField();
        System.out.println("子类内部可直接读 protected 字段 source: " + viaField);
        System.out.println("与 getSource() 是同一个引用: " + (viaField == fieldEvent.getSource()));
        ClickEvent fieldClick = new ClickEvent("登录按钮", "login");
        System.out.println("子类在自定义方法里使用 source: " + fieldClick.describe());

        section("toString-format");
        EventObject tsEvent = new EventObject("按钮");
        System.out.println(tsEvent.toString());
        System.out.println("与「类名[source=事件源]」拼接一致: " + tsEvent.toString().equals("java.util.EventObject[source=按钮]"));
        HoverEvent tsHover = new HoverEvent("鼠标");
        System.out.println(tsHover.toString());
        System.out.println("子类前缀是自己的运行时类名: " + tsHover.toString().startsWith(HoverEvent.class.getName() + "[source="));
    }
}
