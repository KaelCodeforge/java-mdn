---
title: TooManyListenersException
compat: java.util.TooManyListenersException
---

# TooManyListenersException

**`TooManyListenersException`** 是 Java 事件模型中用于标注单播事件源的受检异常：单播监听器源同一时刻只允许注册一个监听器，再注册就会抛出它。

```java
public class TooManyListenersException extends Exception
```

## 描述

官方文档说明，`TooManyListenersException` 是 Java 事件模型的一部分，用来标注并实现「多播事件源的单播特例」。

通常的事件监听器注册方法形如 `void addXyzEventListener(...)`，本来是多播语义，允许多个监听器注册。如果某个具体实现的方法声明了 `throws TooManyListenersException`，就是在用它标注该接口实现的是单播监听器特例：这个事件监听器源在同一时刻只允许注册一个监听器。

换句话说，它既是运行时使用的异常，也是**接口设计上的约定信号**：调用方看到方法签名里的 `throws TooManyListenersException`，就知道这套 `addXyzEventListener` 不是常规的多播注册，而是单播注册；实现方在已经有监听器的情况下再次被要求注册时抛出它。

**受检异常。** 它继承自 `Exception`，不是 `RuntimeException`：调用方必须捕获或在方法签名中声明抛出。它与 `java.util.EventObject`、`java.util.EventListener` 一样，属于 `java.util` 中的事件模型类型。

**构造对象。** 它有两个构造器：无参构造器不设置详细消息；带字符串的构造器保存详细消息（可传入 `null`）。详见 [`TooManyListenersException(...)`](constructors/index.md)。

## 示例

**单播事件源拒绝第二个监听器**

<!-- doctest java/util/TooManyListenersException/TooManyListenersExceptionDemo.java#class-overview -->
```java
UnicastSource source = new UnicastSource();
EventListener first = new EventListener() {
};
EventListener second = new EventListener() {
};
try {
    source.addListener(first);
    System.out.println("注册第一个监听器成功 -> " + (source.listener() == first));
// => 注册第一个监听器成功 -> true
    source.addListener(second);
} catch (TooManyListenersException e) {
    System.out.println("注册第二个监听器抛出 -> " + e.getClass().getName());
// => 注册第二个监听器抛出 -> java.util.TooManyListenersException
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> 单播事件源只允许注册一个监听器
    System.out.println("是受检异常 Exception -> " + (e instanceof Exception));
// => 是受检异常 Exception -> true
    System.out.println("是 RuntimeException -> " + RuntimeException.class.isInstance(e));
// => 是 RuntimeException -> false
    System.out.println("原监听器保持不变 -> " + (source.listener() == first));
// => 原监听器保持不变 -> true
}
```
<!-- /doctest -->

{{Members java.util.TooManyListenersException}}

## 版本兼容性

{{Compat java.util.TooManyListenersException}}

{{MemberCompat java.util.TooManyListenersException}}

## 参见

- [`java.util`](../index.md)：本包全部类型
- [`EventObject`](../EventObject/index.md)：事件模型中的事件对象基类
- [`EventListener`](../EventListener/index.md)：事件模型中的监听器标记接口
- [`TooManyListenersException(...)`](constructors/index.md)：本类的两个构造器
