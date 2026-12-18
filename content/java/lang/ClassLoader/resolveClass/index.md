---
title: resolveClass()
compat: java.lang.ClassLoader#resolveClass
generated: true
---

# resolveClass()

`ClassLoader` 的 `resolveClass` 是实例方法，接收 1 个参数。

```java
protected final void resolveClass(Class<?> type)
```

> 规范原文：Links the specified class. This (misleadingly named) method may be used by a class loader to link a class. If the class c has already been linked, then this method simply returns. Otherwise, the class is linked as described in the "Execution" chapter of &lt;cite&gt;The Java Language Specification&lt;/cite&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>type</code></dt>
<dd>The class to link</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If c is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassLoader#resolveClass}}

## 参见

- {{Jref java.lang.ClassLoader#clearAssertionStatus}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员