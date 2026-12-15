---
title: BootstrapMethodError(...)
compat: java.lang.BootstrapMethodError#constructors
generated: true
---

# BootstrapMethodError(...)

`BootstrapMethodError` 的构造器重载组，共 4 个重载，参数形状见下面的签名块。

```java
public BootstrapMethodError()
public BootstrapMethodError(String str)
public BootstrapMethodError(String str, Throwable cause)
public BootstrapMethodError(Throwable cause)
```

> 规范原文：Thrown to indicate that an invokedynamic instruction has failed to find its bootstrap method, or the bootstrap method has failed to provide a site with a target of the correct type

> 其余重载：Constructs a BootstrapMethodError with the specified detail message

> 其余重载：Constructs a BootstrapMethodError with the specified detail message and cause

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>str</code></dt>
<dd>the detail message</dd>
<dt><code>cause</code></dt>
<dd>the cause, may be null</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.BootstrapMethodError#BootstrapMethodError, java.lang.BootstrapMethodError#BootstrapMethodError-String, java.lang.BootstrapMethodError#BootstrapMethodError-String-Throwable, java.lang.BootstrapMethodError#BootstrapMethodError-Throwable}}

## 参见

- [`BootstrapMethodError`](../index.md) —— 这个类型的全部成员