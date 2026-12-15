---
title: orElse()
compat: java.util.Optional#orElse
generated: true
---

# orElse()

空的时候给兜底值，注意参数会先被求值

`Optional` 的 `orElse` 是实例方法，接收 1 个参数，返回 `T`。

```java
public T orElse(T other)
```

> 规范原文：Return the value if present, otherwise return other

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>other</code></dt>
<dd>the value to be returned if there is no value present, may be null</dd>
</dl>

## 返回值

the value, if present, otherwise other

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Optional#orElse}}

## 参见

- {{Jref java.util.Optional#empty}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Optional#equals}} —— 同类的方法，放在一起看更清楚
- [`Optional`](../index.md) —— 这个类型的全部成员