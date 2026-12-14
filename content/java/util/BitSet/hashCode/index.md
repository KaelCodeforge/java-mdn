---
title: hashCode()
compat: java.util.BitSet#hashCode
generated: true
---

# hashCode()

`BitSet` 的 `hashCode` 是实例方法，不接收参数，返回 `int`。

```java
public int hashCode()
```

> 规范原文：Returns the hash code value for this bit set. The hash code depends only on which bits are set within this BitSet. The hash code is defined to be the result of the following calculation: &lt;pre&gt; public int hashCode() { long h = 1234; long[] words = toLongArray(); for (int i = words.length; --i &gt;= 0; ) h ^= words[i] * (i + 1); return (int)((h &gt;&gt; 32) ^ h); }&lt;/pre&gt; Note that the ha…

## 返回值

the hash code value for this bit set

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.BitSet#hashCode}}

## 参见

- {{Jref java.util.BitSet#and}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.BitSet#andNot}} —— 同类的方法，放在一起看更清楚
- [`BitSet`](../index.md) —— 这个类型的全部成员