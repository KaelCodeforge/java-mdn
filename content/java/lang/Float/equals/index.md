---
title: equals()
compat: java.lang.Float#equals
generated: true
---

# equals()

`Float` 的 `equals` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean equals(Object object)
```

> 规范原文：Compares this object against the specified object. The result is true if and only if the argument is not null and is a Float object that represents a float with the same value as the float represented by this object. For this purpose, two float values are considered to be the same if and only if the method #floatToIntBits(float) returns the identical int value when applied to each. Note that in mo…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>object</code></dt>
<dd>the object to be compared</dd>
</dl>

## 返回值

true if the objects are the same; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Float#equals}}

## 参见

- {{Jref java.lang.Float#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Float#compare}} —— 同类的方法，放在一起看更清楚
- [`Float`](../index.md) —— 这个类型的全部成员