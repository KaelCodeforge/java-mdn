---
title: compareTo()
compat: java.lang.Byte#compareTo
generated: true
---

# compareTo()

`Byte` 的 `compareTo` 是实例方法，接收 1 个参数，返回 `int`。

```java
public int compareTo(Byte anotherByte)
```

> 规范原文：Compares two Byte objects numerically

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>anotherByte</code></dt>
<dd>the Byte to be compared</dd>
</dl>

## 返回值

the value 0 if this Byte is equal to the argument Byte; a value less than 0 if this Byte is numerically less than the argument Byte; and a value greater than 0 if this Byte is numerically greater than the argument Byte (signed comparison)

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Byte#compareTo}}

## 参见

- {{Jref java.lang.Byte#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Byte#compare}} —— 同类的方法，放在一起看更清楚
- [`Byte`](../index.md) —— 这个类型的全部成员