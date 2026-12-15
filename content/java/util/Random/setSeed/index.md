---
title: setSeed()
compat: java.util.Random#setSeed
generated: true
---

# setSeed()

`Random` 的 `setSeed` 是实例方法，接收 1 个参数。

```java
public void setSeed(long seed)
```

> 规范原文：Sets the seed of this random number generator using a single long seed. The general contract of setSeed is that it alters the state of this random number generator object so as to be in exactly the same state as if it had just been created with the argument seed as a seed. The method setSeed is implemented by class Random by atomically updating the seed to &lt;pre&gt;(seed ^ 0x5DEECE66DL) & ((1L &…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>seed</code></dt>
<dd>the initial seed</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Random#setSeed}}

## 参见

- {{Jref java.util.Random#doubles}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Random#ints}} —— 同类的方法，放在一起看更清楚
- [`Random`](../index.md) —— 这个类型的全部成员