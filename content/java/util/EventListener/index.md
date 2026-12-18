---
title: EventListener
compat: java.util.EventListener
---

# EventListener

**`EventListener`** 是一个标记接口（tagging interface）：所有事件监听器接口都必须继承它。它自己没有任何方法，唯一的作用是在类型系统里给「监听器」打上统一标签，让事件源和容器可以按 `EventListener` 类型统一存放、传递和筛选监听器。

```java
public interface EventListener
```

## 描述

`EventListener` 不定义任何回调方法，也不提供任何行为，它只表达一个约定：**一个接口如果表示事件监听器，就应当扩展 `EventListener`**。具体的回调签名由各个监听器接口自己声明，例如 `java.awt.event.ActionListener`、`java.beans.PropertyChangeListener`、`javax.swing.event.ChangeListener`，以及各种自定义监听器。

**为什么需要这个空接口。** 事件驱动代码里常见两类操作：一是事件源把监听器统一收集到 `List<EventListener>` 之类的容器里，二是工具方法只关心「这是一个监听器」而不关心回调细节。有了共同父接口，`List<EventListener>` 才能同时接受各种监听器；反过来，不带泛型的旧式 API 接收 `EventListener`，调用方再按具体监听器接口转型。标记接口在编译期就把「误传一个普通对象」挡在门外。

**和普通接口的区别。** 标记接口没有抽象方法，因此**不能用 lambda 表达式实现它**；需要空实现时写匿名类 `new EventListener() {}`。也因为没有任何方法，实现 `EventListener` 的接口往往还有自己的抽象方法，例如自定义监听器接口 `interface MessageListener extends EventListener { void onMessage(String message); }`，这时 `EventListener` 只是它继承链上的一环。

**和 `EventObject` 的配合。** `EventListener` 管「监听器这一侧」，`java.util.EventObject` 管「事件对象那一侧」，两者构成 Java 事件模型的最小公共约定；标准库里的 `EventListenerProxy` 则实现了 `EventListener`，用于包装另一个监听器并附带额外参数。

**怎么写。** 声明监听器接口时让它 `extends EventListener`；事件源内部用 `EventListener` 作为存储类型，注册方法参数也接收 `EventListener`；分发事件前用 `instanceof` 检查具体监听器类型再强转调用。如果把一个只实现了 `EventListener` 的纯标记对象强转成某个具体监听器接口，会抛出 `ClassCastException`，因此注册处或分发处应做类型检查。

## 示例

**标记接口本身没有方法，监听器接口继承它以表明身份**

<!-- doctest java/util/EventListener/EventListenerBasics.java#EventListener-class -->
```java
System.out.println("EventListener 是接口 -> " + EventListener.class.isInterface());
// => EventListener 是接口 -> true
System.out.println("自身声明的方法数 -> " + EventListener.class.getDeclaredMethods().length);
// => 自身声明的方法数 -> 0
System.out.println("MessageListener 继承 EventListener -> "
        + EventListener.class.isAssignableFrom(MessageListener.class));
// => MessageListener 继承 EventListener -> true
```
<!-- /doctest -->

**按 EventListener 类型注册并在分发时判断具体监听器**

<!-- doctest java/util/EventListener/EventListenerBasics.java#EventListener-register -->
```java
final StringBuilder received = new StringBuilder();
MessageListener listener = new MessageListener() {
    public void onMessage(String message) {
        received.append(message);
    }
};
MessageBox box = new MessageBox();
box.register(listener);
System.out.println("已注册监听器数量 -> " + box.size());
// => 已注册监听器数量 -> 1
box.publish("hello");
System.out.println("监听器收到 -> " + received.toString());
// => 监听器收到 -> hello
System.out.println("监听器是 EventListener -> " + (listener instanceof EventListener));
// => 监听器是 EventListener -> true
```
<!-- /doctest -->

**用 EventListener 容器存放监听器，再转型回具体接口**

<!-- doctest java/util/EventListener/EventListenerBasics.java#EventListener-typed-container -->
```java
List<EventListener> listeners = new ArrayList<EventListener>();
listeners.add(listener);
EventListener asEvent = listeners.get(0);
System.out.println("从容器取出后仍是同一个对象 -> " + (asEvent == listener));
// => 从容器取出后仍是同一个对象 -> true
System.out.println("可转型回 MessageListener -> " + (asEvent instanceof MessageListener));
// => 可转型回 MessageListener -> true
((MessageListener) asEvent).onMessage("!");
System.out.println("再次收到 -> " + received.toString());
// => 再次收到 -> hello!
```
<!-- /doctest -->

**只有标记、没有回调方法的监听器会被跳过，强转会失败**

<!-- doctest java/util/EventListener/EventListenerBasics.java#EventListener-plain-tag -->
```java
EventListener plain = new EventListener() {
};
MessageBox plainBox = new MessageBox();
plainBox.register(plain);
plainBox.publish("ignored");
System.out.println("纯标记监听器也被保存 -> " + (plainBox.size() == 1));
// => 纯标记监听器也被保存 -> true
System.out.println("分发时被跳过，收到内容不变 -> " + received.toString());
// => 分发时被跳过，收到内容不变 -> hello!
try {
    ((MessageListener) plain).onMessage("boom");
} catch (ClassCastException e) {
    System.out.println("不是 MessageListener 时强转失败 -> " + e.getClass().getSimpleName());
// => 不是 MessageListener 时强转失败 -> ClassCastException
}
```
<!-- /doctest -->

{{Members java.util.EventListener}}

## 版本兼容性

{{Compat java.util.EventListener}}

{{MemberCompat java.util.EventListener}}

## 参见

- [`EventListenerProxy`](../EventListenerProxy/index.md) —— 包装另一个 `EventListener` 并附带参数的抽象代理
- [`EventObject`](../EventObject/index.md) —— 所有事件对象的公共父类
- [`java.util`](../index.md) —— 本包全部类型
