---
title: toString()
compat: java.util.UUID#toString
generated: true
---

# toString()

`UUID` 的 `toString` 是实例方法，不接收参数，返回 `String`。

```java
public String toString()
```

> 规范原文：Returns a String object representing this UUID. The UUID string representation is as described by this BNF: &lt;blockquote&gt;&lt;pre&gt; UUID = &lt;time_low&gt; "-" &lt;time_mid&gt; "-" &lt;time_high_and_version&gt; "-" &lt;variant_and_sequence&gt; "-" &lt;node&gt; time_low = 4*&lt;hexOctet&gt; time_mid = 2*&lt;hexOctet&gt; time_high_and_version = 2*&lt;hexOctet&gt; variant_and_sequence = 2*&lt;h…

## 返回值

A string representation of this UUID

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.UUID#toString}}

## 参见

- {{Jref java.util.UUID#clockSequence}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.UUID#compareTo}} —— 同类的方法，放在一起看更清楚
- [`UUID`](../index.md) —— 这个类型的全部成员