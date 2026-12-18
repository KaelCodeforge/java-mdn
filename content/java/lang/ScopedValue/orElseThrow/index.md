---
title: orElseThrow()
compat: java.lang.ScopedValue#orElseThrow
generated: true
---

# orElseThrow()

`ScopedValue` 的 `orElseThrow` 是实例方法，接收 1 个参数，返回 `T`。

```java
public T orElseThrow(java.util.function.Supplier<? extends X> exceptionSupplier)
```

> 规范原文：Returns the value of this scoped value if bound in the current thread, otherwise throws an exception produced by the exception supplying function

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>exceptionSupplier</code></dt>
<dd>the supplying function that produces the exception to throw</dd>
</dl>

## 返回值

the value of the scoped value if bound in the current thread

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the scoped value is not bound in the current thread | `X` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ScopedValue#orElseThrow}}

## 参见

- {{Jref java.lang.ScopedValue#get}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ScopedValue#hashCode}} —— 同类的方法，放在一起看更清楚
- [`ScopedValue`](../index.md) —— 这个类型的全部成员