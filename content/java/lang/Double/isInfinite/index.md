---
title: isInfinite()
compat: java.lang.Double#isInfinite
generated: true
---

# isInfinite()

`Double` 的 `isInfinite` 是实例方法，不接收参数，返回 `boolean`，共 2 个重载。

```java
public boolean isInfinite()
public static boolean isInfinite(double value)
```

> 规范原文：Returns true if this Double value is infinitely large in magnitude, false otherwise

> 其余重载：Returns true if the specified number is infinitely large in magnitude, false otherwise

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the value to be tested</dd>
</dl>

## 返回值

- true if the value represented by this object is positive infinity or negative infinity; false otherwise
- true if the value of the argument is positive infinity or negative infinity; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Double#isInfinite, java.lang.Double#isInfinite-double}}

## 参见

- {{Jref java.lang.Double#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Double#compare}} —— 同类的方法，放在一起看更清楚
- [`Double`](../index.md) —— 这个类型的全部成员