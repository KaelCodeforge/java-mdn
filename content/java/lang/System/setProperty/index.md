---
title: setProperty()
compat: java.lang.System#setProperty
generated: true
---

# setProperty()

`System` 的 `setProperty` 是静态方法，接收 2 个参数，返回 `String`。

```java
public static String setProperty(String key, String value)
```

> 规范原文：Sets the system property indicated by the specified key. First, if a security manager exists, its SecurityManager.checkPermission method is called with a PropertyPermission(key, "write") permission. This may result in a SecurityException being thrown. If no exception is thrown, the specified property is set to the given value

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>the name of the system property</dd>
<dt><code>value</code></dt>
<dd>the value of the system property</dd>
</dl>

## 返回值

the previous value of the system property, or null if it did not have one

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.System#setProperty}}

## 参见

- {{Jref java.lang.System#arraycopy}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.System#clearProperty}} —— 同类的方法，放在一起看更清楚
- [`System`](../index.md) —— 这个类型的全部成员