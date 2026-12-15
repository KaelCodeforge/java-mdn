---
title: AbstractMethodError(...)
compat: java.lang.AbstractMethodError#constructors
generated: true
---

# AbstractMethodError(...)

`AbstractMethodError` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public AbstractMethodError()
public AbstractMethodError(String str)
```

> 规范原文：Thrown when an application tries to call an abstract method. Normally, this error is caught by the compiler; this error can only occur at run time if the definition of some class has incompatibly changed since the currently executing method was last compiled

> 其余重载：Constructs an AbstractMethodError with the specified detail message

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

{{Compat java.lang.AbstractMethodError#AbstractMethodError, java.lang.AbstractMethodError#AbstractMethodError-String}}

## 参见

- [`AbstractMethodError`](../index.md) —— 这个类型的全部成员