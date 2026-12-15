---
title: equals()
compat: java.util.Date#equals
generated: true
---

# equals()

`Date` 的 `equals` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean equals(Object object)
```

> 规范原文：Compares two dates for equality. The result is true if and only if the argument is not null and is a Date object that represents the same point in time, to the millisecond, as this object. Thus, two Date objects are equal if and only if the getTime method returns the same long value for both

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

{{Compat java.util.Date#equals}}

## 参见

- {{Jref java.util.Date#UTC}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Date#after}} —— 同类的方法，放在一起看更清楚
- [`Date`](../index.md) —— 这个类型的全部成员