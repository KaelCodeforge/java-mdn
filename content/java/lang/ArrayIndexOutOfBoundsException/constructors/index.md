---
title: ArrayIndexOutOfBoundsException(...)
compat: java.lang.ArrayIndexOutOfBoundsException#constructors
generated: true
---

# ArrayIndexOutOfBoundsException(...)

`ArrayIndexOutOfBoundsException` 的构造器重载组，共 3 个重载，参数形状见下面的签名块。

```java
public ArrayIndexOutOfBoundsException()
public ArrayIndexOutOfBoundsException(String str)
public ArrayIndexOutOfBoundsException(int index)
```

> 规范原文：Thrown to indicate that an array has been accessed with an illegal index. The index is either negative or greater than or equal to the size of the array

> 其余重载：Constructs an ArrayIndexOutOfBoundsException class with the specified detail message

> 其余重载：Constructs a new ArrayIndexOutOfBoundsException class with an argument indicating the illegal index

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>str</code></dt>
<dd>the detail message</dd>
<dt><code>index</code></dt>
<dd>the illegal index</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ArrayIndexOutOfBoundsException#ArrayIndexOutOfBoundsException, java.lang.ArrayIndexOutOfBoundsException#ArrayIndexOutOfBoundsException-String, java.lang.ArrayIndexOutOfBoundsException#ArrayIndexOutOfBoundsException-int}}

## 参见

- [`ArrayIndexOutOfBoundsException`](../index.md) —— 这个类型的全部成员