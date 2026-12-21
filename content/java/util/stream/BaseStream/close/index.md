---
title: close()
compat: java.util.stream.BaseStream#close
---

# close()

```java
public abstract void close()
```

## 描述

`BaseStream` 的 **`close()`** 关闭这条流，并触发该流管道上所有通过 [`onClose`](../onClose/index.md) 注册过的关闭处理器。

`close()` 重写了 `AutoCloseable.close()`，并且不声明任何受检异常，所以流可以直接用在 try-with-resources 中，离开代码块时自动关闭。关闭会把流标记为已消费，之后不应再对它执行流操作。

处理器按注册顺序执行；即使前面的处理器抛出异常，后面的处理器仍然会全部执行。若处理器抛出异常，第一个异常会抛给 `close()` 的调用方，其余异常作为 suppressed 附加在它身上。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 某个关闭处理器抛出异常 | 该异常本身转交给 `close()` 的调用方 |
| 多个关闭处理器都抛出异常 | 第一个抛出的异常作为主异常，其余以 suppressed 附加在主异常上 |

## 示例

**关闭流时执行注册的处理器**

<!-- doctest java/util/stream/BaseStream/BaseStreamJob080.java#close-basic -->
```java
List<String> log = new ArrayList<String>();
Stream<String> stream = Stream.of("a", "b").onClose(() -> log.add("closed-1"));
System.out.println("close 前 log = " + log);
// => close 前 log = []
stream.close();
System.out.println("close 后 log = " + log);
// => close 后 log = [closed-1]
```
<!-- /doctest -->

`stream.close()` 一调用，`onClose` 里注册的任务就执行了。

**处理器抛出的异常如何转交**

<!-- doctest java/util/stream/BaseStream/BaseStreamJob080.java#close-exception -->
```java
Stream<String> failing = Stream.of("a")
        .onClose(() -> {
            throw new IllegalArgumentException("handler-1");
        })
        .onClose(() -> {
            throw new IllegalStateException("handler-2");
        });
try {
    failing.close();
} catch (RuntimeException e) {
    System.out.println("主异常 = " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 主异常 = IllegalArgumentException: handler-1
    System.out.println("suppressed 个数 = " + e.getSuppressed().length);
// => suppressed 个数 = 1
    System.out.println("suppressed[0] = " + e.getSuppressed()[0]);
// => suppressed[0] = java.lang.IllegalStateException: handler-2
}
```
<!-- /doctest -->

两个处理器都抛了异常：`close()` 抛出的是先注册的那个 `IllegalArgumentException`，后一个 `IllegalStateException` 成了它的 suppressed 异常。

## 版本兼容性

{{Compat java.util.stream.BaseStream#close}}

## 参见

- {{Jref java.util.stream.BaseStream#onClose}} —— 注册关闭处理器，真正执行发生在 `close()`
- {{Jref java.lang.AutoCloseable#close}} —— 被重写并收窄了异常声明的接口方法
- [`BaseStream`](../index.md) —— 这个类型的全部成员
