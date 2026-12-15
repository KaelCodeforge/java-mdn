---
title: compareTo()
compat: java.lang.Enum#compareTo
generated: true
---

# compareTo()

`Enum` 的 `compareTo` 是实例方法，接收 1 个参数，返回 `int`。

```java
public int compareTo(E element)
```

> 规范原文：Compares this enum with the specified object for order. Returns a negative integer, zero, or a positive integer as this object is less than, equal to, or greater than the specified object. Enum constants are only comparable to other enum constants of the same enum type. The natural order implemented by this method is the order in which the constants are declared

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>element</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `int`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Enum#compareTo}}

## 参见

- {{Jref java.lang.Enum#equals}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Enum#getDeclaringClass}} —— 同类的方法，放在一起看更清楚
- [`Enum`](../index.md) —— 这个类型的全部成员