---
title: ifPresent()
compat: java.util.OptionalDouble#ifPresent
generated: true
---

# ifPresent()

`OptionalDouble` 的 `ifPresent` 是实例方法，接收 1 个参数。

```java
public void ifPresent(java.util.function.DoubleConsumer consumer)
```

> 规范原文：Have the specified consumer accept the value if a value is present, otherwise do nothing

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>consumer</code></dt>
<dd>block to be executed if a value is present</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if value is present and consumer is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.OptionalDouble#ifPresent}}

## 参见

- {{Jref java.util.OptionalDouble#empty}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.OptionalDouble#equals}} —— 同类的方法，放在一起看更清楚
- [`OptionalDouble`](../index.md) —— 这个类型的全部成员