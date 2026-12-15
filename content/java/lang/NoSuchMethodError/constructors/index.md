---
title: NoSuchMethodError(...)
compat: java.lang.NoSuchMethodError#constructors
generated: true
---

# NoSuchMethodError(...)

`NoSuchMethodError` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public NoSuchMethodError()
public NoSuchMethodError(String str)
```

> 规范原文：Thrown if an application tries to call a specified method of a class (either static or instance), and that class no longer has a definition of that method. Normally, this error is caught by the compiler; this error can only occur at run time if the definition of a class has incompatibly changed

> 其余重载：Constructs a NoSuchMethodError with the specified detail message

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

{{Compat java.lang.NoSuchMethodError#NoSuchMethodError, java.lang.NoSuchMethodError#NoSuchMethodError-String}}

## 参见

- [`NoSuchMethodError`](../index.md) —— 这个类型的全部成员