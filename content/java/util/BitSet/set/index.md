---
title: set()
compat: java.util.BitSet#set
generated: true
---

# set()

`BitSet` 的 `set` 是实例方法，接收 1 个参数，共 4 个重载。

```java
public void set(int bitIndex)
public void set(int bitIndex, boolean value)
public void set(int fromIndex, int toIndex)
public void set(int fromIndex, int toIndex, boolean value)
```

> 规范原文：Sets the bit at the specified index to true

> 其余重载：Sets the bit at the specified index to the specified value

> 其余重载：Sets the bits from the specified fromIndex (inclusive) to the specified toIndex (exclusive) to true

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>bitIndex</code></dt>
<dd>a bit index</dd>
<dt><code>value</code></dt>
<dd>a boolean value to set</dd>
<dt><code>fromIndex</code></dt>
<dd>index of the first bit to be set</dd>
<dt><code>toIndex</code></dt>
<dd>index after the last bit to be set</dd>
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

{{Compat java.util.BitSet#set-int, java.util.BitSet#set-int-boolean, java.util.BitSet#set-int-int, java.util.BitSet#set-int-int-boolean}}

## 参见

- {{Jref java.util.BitSet#and}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.BitSet#andNot}} —— 同类的方法，放在一起看更清楚
- [`BitSet`](../index.md) —— 这个类型的全部成员