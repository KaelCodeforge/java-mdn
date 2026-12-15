---
title: flip()
compat: java.util.BitSet#flip
generated: true
---

# flip()

`BitSet` 的 `flip` 是实例方法，接收 1 个参数，共 2 个重载。

```java
public void flip(int bitIndex)
public void flip(int fromIndex, int toIndex)
```

> 规范原文：Sets the bit at the specified index to the complement of its current value

> 其余重载：Sets each bit from the specified fromIndex (inclusive) to the specified toIndex (exclusive) to the complement of its current value

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>bitIndex</code></dt>
<dd>the index of the bit to flip</dd>
<dt><code>fromIndex</code></dt>
<dd>index of the first bit to flip</dd>
<dt><code>toIndex</code></dt>
<dd>index after the last bit to flip</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified index is negative | `IndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.BitSet#flip-int, java.util.BitSet#flip-int-int}}

## 参见

- {{Jref java.util.BitSet#and}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.BitSet#andNot}} —— 同类的方法，放在一起看更清楚
- [`BitSet`](../index.md) —— 这个类型的全部成员