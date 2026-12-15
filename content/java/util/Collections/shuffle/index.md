---
title: shuffle()
compat: java.util.Collections#shuffle
generated: true
---

# shuffle()

`Collections` 的 `shuffle` 是静态方法，接收 1 个参数，共 2 个重载。

```java
public static void shuffle(java.util.List<?> list)
public static void shuffle(java.util.List<?> list, java.util.Random rnd)
```

> 规范原文：Randomly permutes the specified list using a default source of randomness. All permutations occur with approximately equal likelihood. The hedge "approximately" is used in the foregoing description because default source of randomness is only approximately an unbiased source of independently chosen bits. If it were a perfect source of randomly chosen bits, then the algorithm would choose permutati…

> 其余重载：Randomly permute the specified list using the specified source of randomness. All permutations occur with equal likelihood assuming that the source of randomness is fair. This implementation traverses the list backwards, from the last element up to the second, repeatedly swapping a randomly selected…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>list</code></dt>
<dd>the list to be shuffled</dd>
<dt><code>rnd</code></dt>
<dd>the source of randomness to use to shuffle the list</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified list or its list-iterator does not support the set op… | `UnsupportedOperationException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#shuffle-List, java.util.Collections#shuffle-List-Random}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员