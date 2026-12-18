---
title: setSigners()
compat: java.lang.ClassLoader#setSigners
generated: true
---

# setSigners()

`ClassLoader` 的 `setSigners` 是实例方法，接收 2 个参数。

```java
protected final void setSigners(Class<?> type, Object[] signers)
```

> 规范原文：Sets the signers of a class. This should be invoked after defining a class

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>type</code></dt>
<dd>The Class object</dd>
<dt><code>signers</code></dt>
<dd>The signers for the class</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassLoader#setSigners}}

## 参见

- {{Jref java.lang.ClassLoader#clearAssertionStatus}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员