---
title: ifPresent()
compat: java.util.Optional#ifPresent
generated: true
---

# ifPresent()

有值才执行这段代码，空就什么都不做

`Optional` 的 `ifPresent` 是实例方法，接收 1 个参数。

```java
public void ifPresent(java.util.function.Consumer<? super T> consumer)
```

> 规范原文：If a value is present, invoke the specified consumer with the value, otherwise do nothing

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

{{Compat java.util.Optional#ifPresent}}

## 参见

- {{Jref java.util.Optional#empty}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Optional#equals}} —— 同类的方法，放在一起看更清楚
- [`Optional`](../index.md) —— 这个类型的全部成员