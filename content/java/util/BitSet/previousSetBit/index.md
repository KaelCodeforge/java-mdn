---
title: previousSetBit()
compat: java.util.BitSet#previousSetBit
generated: true
---

# previousSetBit()

`BitSet` 的 `previousSetBit` 是实例方法，接收 1 个参数，返回 `int`。

```java
public int previousSetBit(int fromIndex)
```

> 规范原文：Returns the index of the nearest bit that is set to true that occurs on or before the specified starting index. If no such bit exists, or if -1 is given as the starting index, then -1 is returned. To iterate over the true bits in a BitSet, use the following loop: &lt;pre&gt; for (int i = bs.length(); (i = bs.previousSetBit(i-1)) &gt;= 0; ) { // operate on index i here }&lt;/pre&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>fromIndex</code></dt>
<dd>the index to start checking from (inclusive)</dd>
</dl>

## 返回值

the index of the previous set bit, or -1 if there is no such bit

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified index is less than -1 | `IndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.BitSet#previousSetBit}}

## 参见

- {{Jref java.util.BitSet#and}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.BitSet#andNot}} —— 同类的方法，放在一起看更清楚
- [`BitSet`](../index.md) —— 这个类型的全部成员