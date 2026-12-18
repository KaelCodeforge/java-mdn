---
title: orElse()
compat: java.lang.ScopedValue#orElse
generated: true
---

# orElse()

`ScopedValue` 的 `orElse` 是实例方法，接收 1 个参数，返回 `T`。

```java
public T orElse(T other)
```

> 规范原文：Returns the value of this scoped value if bound in the current thread, otherwise returns other

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>other</code></dt>
<dd>the value to return if not bound, can be null</dd>
</dl>

## 返回值

the value of the scoped value if bound, otherwise other

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ScopedValue#orElse}}

## 参见

- {{Jref java.lang.ScopedValue#get}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ScopedValue#hashCode}} —— 同类的方法，放在一起看更清楚
- [`ScopedValue`](../index.md) —— 这个类型的全部成员