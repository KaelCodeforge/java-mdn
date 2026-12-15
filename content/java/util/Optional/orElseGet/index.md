---
title: orElseGet()
compat: java.util.Optional#orElseGet
generated: true
---

# orElseGet()

空的时候调 supplier 现算兜底值，懒求值

`Optional` 的 `orElseGet` 是实例方法，接收 1 个参数，返回 `T`。

```java
public T orElseGet(java.util.function.Supplier<? extends T> other)
```

> 规范原文：Return the value if present, otherwise invoke other and return the result of that invocation

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>other</code></dt>
<dd>a Supplier whose result is returned if no value is present</dd>
</dl>

## 返回值

the value if present otherwise the result of other.get()

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if value is not present and other is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Optional#orElseGet}}

## 参见

- {{Jref java.util.Optional#empty}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Optional#equals}} —— 同类的方法，放在一起看更清楚
- [`Optional`](../index.md) —— 这个类型的全部成员