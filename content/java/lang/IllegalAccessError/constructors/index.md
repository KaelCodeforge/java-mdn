---
title: IllegalAccessError(...)
compat: java.lang.IllegalAccessError#constructors
generated: true
---

# IllegalAccessError(...)

`IllegalAccessError` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public IllegalAccessError()
public IllegalAccessError(String str)
```

> 规范原文：Thrown if an application attempts to access or modify a field, or to call a method that it does not have access to. Normally, this error is caught by the compiler; this error can only occur at run time if the definition of a class has incompatibly changed

> 其余重载：Constructs an IllegalAccessError with the specified detail message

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

{{Compat java.lang.IllegalAccessError#IllegalAccessError, java.lang.IllegalAccessError#IllegalAccessError-String}}

## 参见

- [`IllegalAccessError`](../index.md) —— 这个类型的全部成员