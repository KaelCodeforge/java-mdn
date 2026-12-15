---
title: CloneNotSupportedException(...)
compat: java.lang.CloneNotSupportedException#constructors
generated: true
---

# CloneNotSupportedException(...)

`CloneNotSupportedException` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public CloneNotSupportedException()
public CloneNotSupportedException(String str)
```

> 规范原文：Thrown to indicate that the clone method in class Object has been called to clone an object, but that the object's class does not implement the Cloneable interface. Applications that override the clone method can also throw this exception to indicate that an object could not or should not be cloned

> 其余重载：Constructs a CloneNotSupportedException with the specified detail message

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

{{Compat java.lang.CloneNotSupportedException#CloneNotSupportedException, java.lang.CloneNotSupportedException#CloneNotSupportedException-String}}

## 参见

- [`CloneNotSupportedException`](../index.md) —— 这个类型的全部成员