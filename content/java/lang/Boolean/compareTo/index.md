---
title: compareTo()
compat: java.lang.Boolean#compareTo
generated: true
---

# compareTo()

`Boolean` 的 `compareTo` 是实例方法，接收 1 个参数，返回 `int`。

```java
public int compareTo(Boolean value)
```

> 规范原文：Compares this Boolean instance with another

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the Boolean instance to be compared</dd>
</dl>

## 返回值

zero if this object represents the same boolean value as the argument; a positive value if this object represents true and the argument represents false; and a negative value if this object represents false and the argument represents true

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the argument is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Boolean#compareTo}}

## 参见

- {{Jref java.lang.Boolean#booleanValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Boolean#compare}} —— 同类的方法，放在一起看更清楚
- [`Boolean`](../index.md) —— 这个类型的全部成员