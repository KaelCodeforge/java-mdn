---
title: EventListenerProxy
compat: java.util.EventListenerProxy
---

# EventListenerProxy

**`EventListenerProxy`** 是事件监听器的抽象包装类：它在包装一个监听器的同时，把一组附加参数和这个监听器关联在一起。

```java
public abstract class EventListenerProxy<T> implements java.util.EventListener
```

## 描述

`EventListenerProxy` 是 `EventListener` 的抽象包装类，用来把一组附加参数与监听器关联起来。子类必须自己提供这些附加参数或实参的存储与访问方法；父类只负责保存被包装的监听器并把它交还给调用方。

**一个典型场景。** 假设一个 JavaBean 支持按属性名监听变更，添加监听器的方法签名有两个参数：

```java
public void addPropertyChangeListener(String propertyName,
                                      PropertyChangeListener listener)
```

如果这个 Bean 还提供了无参数的读取监听器方法：

```java
public PropertyChangeListener[] getPropertyChangeListeners()
```

那么返回的数组里可能包含内部的 `PropertyChangeListener`，它们同时也是 `PropertyChangeListenerProxy` 对象：代理在 `PropertyChangeListener` 之外多带了一个属性名。调用方如果关心某个具体属性的监听器，就需要检查数组元素是不是代理类（例如用 `instanceof PropertyChangeListenerProxy`），再取出属性名或通过 [`getListener()`](getListener/index.md) 找出真正被包装的监听器。

| 成员 | 作用 |
|---|---|
| [`EventListenerProxy(...)`](EventListenerProxy/index.md) | 为指定监听器创建包装代理 |
| [`getListener()`](getListener/index.md) | 取回被包装的监听器 |

**子类怎么写。** 典型做法是声明一个具体的监听器接口作为类型参数（例如 `EventListenerProxy<PropertyChangeListener>`），子类构造器把监听器交给 `super(listener)`，再保存自己的附加参数并提供读取方法。`java.beans.PropertyChangeListenerProxy` 就是标准库里按这种方式实现的一个例子。

## 示例

定义一个带附加参数 `language` 的代理子类，把监听器包装成普通 `EventListener` 注册，再通过类型检查识别代理并取回监听器。

<!-- doctest java/util/EventListenerProxy/EventListenerProxyBasics.java#EventListenerProxy-class -->
```java
final GreetingListener target = new GreetingListener() {
    public String greet(String who) {
        return "你好，" + who;
    }
};
EventListener registered = new GreetingListenerProxy("zh", target);
System.out.println("proxy 是 EventListener: " + (registered instanceof EventListener));
// => proxy 是 EventListener: true
System.out.println("proxy 是 EventListenerProxy: " + (registered instanceof EventListenerProxy));
// => proxy 是 EventListenerProxy: true
if (registered instanceof GreetingListenerProxy) {
    GreetingListenerProxy named = (GreetingListenerProxy) registered;
    System.out.println("附加参数 language: " + named.getLanguage());
// => 附加参数 language: zh
    System.out.println("调用被包装的监听器: " + named.getListener().greet("小明"));
// => 调用被包装的监听器: 你好，小明
}
```
<!-- /doctest -->

{{Members java.util.EventListenerProxy}}

## 版本兼容性

{{Compat java.util.EventListenerProxy}}

{{MemberCompat java.util.EventListenerProxy}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`EventListener`](../EventListener/index.md) —— 被包装对象的标记接口
- [`EventObject`](../EventObject/index.md) —— 事件的根类，与本类分属事件模型的事件与监听器两端
- {{Jref java.util.EventListenerProxy#getListener}} —— 取回被包装的监听器
