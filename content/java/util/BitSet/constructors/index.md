---
title: BitSet(...)
compat: java.util.BitSet#constructors
generated: true
---

# BitSet(...)

`BitSet` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public BitSet()
public BitSet(int nbits)
```

> 规范原文：Creates a new bit set. All bits are initially false

> 其余重载：Creates a bit set whose initial size is large enough to explicitly represent bits with indices in the range 0 through nbits-1. All bits are initially false

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>nbits</code></dt>
<dd>the initial size of the bit set</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified initial size is negative | `NegativeArraySizeException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.BitSet#BitSet, java.util.BitSet#BitSet-int}}

## 参见

- {{Jref java.util.BitSet#and}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.BitSet#andNot}} —— 同类的方法，放在一起看更清楚
- [`BitSet`](../index.md) —— 这个类型的全部成员