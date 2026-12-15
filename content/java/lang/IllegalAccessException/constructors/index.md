---
title: IllegalAccessException(...)
compat: java.lang.IllegalAccessException#constructors
generated: true
---

# IllegalAccessException(...)

`IllegalAccessException` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public IllegalAccessException()
public IllegalAccessException(String str)
```

> 规范原文：An IllegalAccessException is thrown when an application tries to reflectively create an instance (other than an array), set or get a field, or invoke a method, but the currently executing method does not have access to the definition of the specified class, field, method or constructor

> 其余重载：Constructs an IllegalAccessException with a detail message

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>str</code></dt>
<dd>the detail message</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.IllegalAccessException#IllegalAccessException, java.lang.IllegalAccessException#IllegalAccessException-String}}

## 参见

- [`IllegalAccessException`](../index.md) —— 这个类型的全部成员