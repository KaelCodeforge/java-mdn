---
title: OutOfMemoryError(...)
compat: java.lang.OutOfMemoryError#constructors
generated: true
---

# OutOfMemoryError(...)

`OutOfMemoryError` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public OutOfMemoryError()
public OutOfMemoryError(String str)
```

> 规范原文：Thrown when the Java Virtual Machine cannot allocate an object because it is out of memory, and no more memory could be made available by the garbage collector. OutOfMemoryError objects may be constructed by the virtual machine as if writable

> 其余重载：Constructs an OutOfMemoryError with the specified detail message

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

{{Compat java.lang.OutOfMemoryError#OutOfMemoryError, java.lang.OutOfMemoryError#OutOfMemoryError-String}}

## 参见

- [`OutOfMemoryError`](../index.md) —— 这个类型的全部成员