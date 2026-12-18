---
title: Observer
compat: java.util.Observer
---

# Observer

**`Observer`** 是观察者模式中的观察者接口：一个类实现它之后，就能在被观察对象发生变化时收到 `Observable` 发出的 `update` 通知。

```java
public interface Observer
```

## 描述

一个类可以实现 `Observer` 接口，以便在被观察对象发生变化时得到通知。用法分三步：让数据类继承 `Observable`；让关心变化的类实现 `Observer` 并通过 `addObserver` 注册到被观察对象上；数据变化后由被观察对象调用 `notifyObservers`，它就会依次调用每个已注册观察者的 `update` 方法。

**唯一的方法。** 接口只有一个抽象方法 {{Jref java.util.Observer#update}}，接收「发生变化的可观察对象」和「附加参数」两个参数，没有返回值。它是函数式接口，可以直接用 lambda 实现：

```java
Observer printer = (source, argument) -> System.out.println("收到: " + argument);
```

**通知是否发出由被观察对象决定。** 只有 `Observable` 调用了 `setChanged()` 置位变更标记后，`notifyObservers` 才会真的回调观察者；未置位时不会收到任何调用。观察者收到的第二个参数就是 `notifyObservers` 传入的对象，无参重载传入 `null`。多个观察者的通知顺序未作规定，详见 [`Observable`](../Observable/index.md)。

**已被官方标记为废弃。** 官方说明这套事件模型能力有限：通知顺序未指定，而且状态变化与通知并非一一对应。需要更丰富的事件模型可考虑 `java.beans` 包；需要线程间可靠且有顺序的消息传递可考虑 `java.util.concurrent` 包中的并发数据结构；需要响应式流风格可参考 `java.util.concurrent.Flow` API。

## 示例

**注册两个观察者并接收通知**

<!-- doctest java/util/Observer/ObserverBasics.java#class-overview -->
```java
Counter counter = new Counter();
Recorder first = new Recorder("first");
Recorder second = new Recorder("second");
counter.addObserver(first);
counter.addObserver(second);
counter.increment();
counter.notifyObservers("value=" + counter.value());
System.out.println("counter 的值 -> " + counter.value());
// => counter 的值 -> 1
System.out.println("first 收到 -> " + first.log);
// => first 收到 -> [value=1]
System.out.println("second 收到 -> " + second.log);
// => second 收到 -> [value=1]
```
<!-- /doctest -->

**未置位变更标记时收不到通知**

<!-- doctest java/util/Observer/ObserverBasics.java#update-unchanged -->
```java
Counter unchanged = new Counter();
Recorder quiet = new Recorder("quiet");
unchanged.addObserver(quiet);
unchanged.notifyObservers("不会被送达");
System.out.println("未调用 setChanged 时通知，日志为空 -> [" + quiet.log + "]");
// => 未调用 setChanged 时通知，日志为空 -> []
```
<!-- /doctest -->

{{Members java.util.Observer}}

## 版本兼容性

{{Compat java.util.Observer}}

{{MemberCompat java.util.Observer}}

## 参见

- [`java.util`](../index.md)：本包全部类型
- [`Observable`](../Observable/index.md)：被观察对象，负责注册观察者并发出通知
- {{Jref java.util.Observable#addObserver}}：注册观察者
- {{Jref java.util.Observable#notifyObservers}}：触发观察者的 `update`
- [`update()`](update/index.md)：本接口唯一的方法
