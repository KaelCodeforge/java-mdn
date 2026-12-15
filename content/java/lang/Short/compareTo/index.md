---
title: compareTo()
compat: java.lang.Short#compareTo
generated: true
---

# compareTo()

`Short` 的 `compareTo` 是实例方法，接收 1 个参数，返回 `int`。

```java
public int compareTo(Short anotherShort)
```

> 规范原文：Compares two Short objects numerically

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>anotherShort</code></dt>
<dd>the Short to be compared</dd>
</dl>

## 返回值

the value 0 if this Short is equal to the argument Short; a value less than 0 if this Short is numerically less than the argument Short; and a value greater than 0 if this Short is numerically greater than the argument Short (signed comparison)

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Short#compareTo}}

## 参见

- {{Jref java.lang.Short#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Short#compare}} —— 同类的方法，放在一起看更清楚
- [`Short`](../index.md) —— 这个类型的全部成员