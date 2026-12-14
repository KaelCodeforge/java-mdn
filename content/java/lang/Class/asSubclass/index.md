---
title: asSubclass()
compat: java.lang.Class#asSubclass
generated: true
---

# asSubclass()

`Class` 的 `asSubclass` 是实例方法，接收 1 个参数，返回 `Class<? extends U>`。

```java
public Class<? extends U> asSubclass(Class<U>)
```

> 规范原文：Casts this Class object to represent a subclass of the class represented by the specified class object. Checks that the cast is valid, and throws a ClassCastException if it is not. If this method succeeds, it always returns a reference to this class object. This method is useful when a client needs to "narrow" the type of a Class object to pass it to an API that restricts the Class objects that it…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;U&gt;</code></dt>
<dd>the type to cast this class object to</dd>
<dt><code>clazz</code></dt>
<dd>the class of the type to cast this class object to</dd>
</dl>

## 返回值

this Class object, cast to represent a subclass of the specified class object

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if this Class object does not represent a subclass of the specified cl… | `ClassCastException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#asSubclass}}

## 参见

- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#desiredAssertionStatus}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员