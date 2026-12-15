---
title: equals()
compat: java.lang.Double#equals
generated: true
---

# equals()

`Double` 的 `equals` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean equals(Object object)
```

> 规范原文：Compares this object against the specified object. The result is true if and only if the argument is not null and is a Double object that represents a double that has the same value as the double represented by this object. For this purpose, two double values are considered to be the same if and only if the method #doubleToLongBits(double) returns the identical long value when applied to each. Not…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>object</code></dt>
<dd>the object to compare with</dd>
</dl>

## 返回值

true if the objects are the same; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Double#equals}}

## 参见

- {{Jref java.lang.Double#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Double#compare}} —— 同类的方法，放在一起看更清楚
- [`Double`](../index.md) —— 这个类型的全部成员