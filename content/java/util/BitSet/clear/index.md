---
title: clear()
compat: java.util.BitSet#clear
generated: true
---

# clear()

`BitSet` 的 `clear` 是实例方法，不接收参数，共 3 个重载。

```java
public void clear()
public void clear(int bitIndex)
public void clear(int fromIndex, int toIndex)
```

> 规范原文：Sets all of the bits in this BitSet to false

> 其余重载：Sets the bit specified by the index to false

> 其余重载：Sets the bits from the specified fromIndex (inclusive) to the specified toIndex (exclusive) to false

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>bitIndex</code></dt>
<dd>the index of the bit to be cleared</dd>
<dt><code>fromIndex</code></dt>
<dd>index of the first bit to be cleared</dd>
<dt><code>toIndex</code></dt>
<dd>index after the last bit to be cleared</dd>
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

{{Compat java.util.BitSet#clear, java.util.BitSet#clear-int, java.util.BitSet#clear-int-int}}

## 参见

- {{Jref java.util.BitSet#and}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.BitSet#andNot}} —— 同类的方法，放在一起看更清楚
- [`BitSet`](../index.md) —— 这个类型的全部成员