---
title: toString()
compat: java.lang.Short#toString
generated: true
---

# toString()

`Short` 的 `toString` 是实例方法，不接收参数，返回 `String`，共 2 个重载。

```java
public String toString()
public static String toString(short value)
```

> 规范原文：Returns a String object representing this Short's value. The value is converted to signed decimal representation and returned as a string, exactly as if the short value were given as an argument to the java.lang.Short#toString(short) method

> 其余重载：A constant holding the maximum value a short can have, 2&lt;sup&gt;15&lt;/sup&gt;-1

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

a string representation of the value of this object in base 10

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Short#toString, java.lang.Short#toString-short}}

## 参见

- {{Jref java.lang.Short#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Short#compare}} —— 同类的方法，放在一起看更清楚
- [`Short`](../index.md) —— 这个类型的全部成员