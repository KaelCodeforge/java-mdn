---
title: toString()
compat: java.lang.Double#toString
generated: true
---

# toString()

`Double` 的 `toString` 是实例方法，不接收参数，返回 `String`，共 2 个重载。

```java
public String toString()
public static String toString(double value)
```

> 规范原文：Returns a string representation of this Double object. The primitive double value represented by this object is converted to a string exactly as if by the method toString of one argument

> 其余重载：Returns a string representation of the double argument. All characters mentioned below are ASCII characters. &lt;ul&gt; &lt;li&gt;If the argument is NaN, the result is the string "NaN". &lt;li&gt;Otherwise, the result is a string that represents the sign and magnitude (absolute value) of the argumen…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the double to be converted</dd>
</dl>

## 返回值

- a String representation of this object
- a string representation of the argument

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Double#toString, java.lang.Double#toString-double}}

## 参见

- {{Jref java.lang.Double#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Double#compare}} —— 同类的方法，放在一起看更清楚
- [`Double`](../index.md) —— 这个类型的全部成员