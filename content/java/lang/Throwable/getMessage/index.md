---
title: getMessage()
compat: java.lang.Throwable#getMessage
---

# getMessage()

```java
public String getMessage()
```

## 描述

`Throwable` 的 **`getMessage`** 方法返回这个异常的详细消息字符串，就是构造时传给 `message` 参数的文本。用只接收原因（cause）的构造器创建异常时，详细消息是 `cause.toString()`（`cause` 为 `null` 时是 `null`）；用 `Throwable(String, Throwable)` 构造时，`cause` 的消息不会并入本异常的消息。

## 返回值

返回详细消息 `String`。没有提供消息（无参构造器或显式传 `null`）时返回 `null`，而不是空字符串；用只接收原因（cause）的构造器创建异常时返回 `cause.toString()`（`cause` 为 `null` 时返回 `null`）。

## 示例

<!-- doctest java/lang/Throwable/ThrowableBasics.java#getMessage-basic -->
```java
Throwable hasMessage = new Throwable("找不到文件");
System.out.println("getMessage(): " + hasMessage.getMessage());
// => getMessage(): 找不到文件
Throwable noMessage = new Throwable();
System.out.println("无参构造器: " + noMessage.getMessage());
// => 无参构造器: null
Throwable nullMessage2 = new Throwable((String) null);
System.out.println("显式 null: " + nullMessage2.getMessage());
// => 显式 null: null
Throwable fromCause = new Throwable(new IllegalStateException("原因"));
System.out.println("只传 cause 时: " + fromCause.getMessage());
// => 只传 cause 时: java.lang.IllegalStateException: 原因
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Throwable#getMessage}}

## 参见

- {{Jref java.lang.Throwable#getLocalizedMessage}} —— 可被重写的本地化版本
- {{Jref java.lang.Throwable#getCause}} —— 取出原因
- {{Jref java.lang.Throwable#toString}} —— 类名加消息的摘要
- [`Throwable`](../index.md) —— 这个类型的全部成员
