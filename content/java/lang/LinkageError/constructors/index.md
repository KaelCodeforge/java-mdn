---
title: LinkageError(...)
compat: java.lang.LinkageError#constructors
generated: true
---

# LinkageError(...)

`LinkageError` 的构造器重载组，共 3 个重载，参数形状见下面的签名块。

```java
public LinkageError()
public LinkageError(String str)
public LinkageError(String str, Throwable cause)
```

> 规范原文：Subclasses of LinkageError indicate that a class has some dependency on another class; however, the latter class has incompatibly changed after the compilation of the former class

> 其余重载：Constructs a LinkageError with the specified detail message

> 其余重载：Constructs a LinkageError with the specified detail message and cause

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

{{Compat java.lang.LinkageError#LinkageError, java.lang.LinkageError#LinkageError-String, java.lang.LinkageError#LinkageError-String-Throwable}}

## 参见

- [`LinkageError`](../index.md) —— 这个类型的全部成员