---
title: nextBytes()
compat: java.util.Random#nextBytes
generated: true
---

# nextBytes()

`Random` 的 `nextBytes` 是实例方法，接收 1 个参数。

```java
public void nextBytes(byte[] bytes)
```

> 规范原文：Generates random bytes and places them into a user-supplied byte array. The number of random bytes produced is equal to the length of the byte array. The method nextBytes is implemented by class Random as if by: &lt;pre&gt; public void nextBytes(byte[] bytes) { for (int i = 0; i &lt; bytes.length; ) for (int rnd = nextInt(), n = Math.min(bytes.length - i, 4); n-- &gt; 0; rnd &gt;&gt;= 8) bytes[i++…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>bytes</code></dt>
<dd>the byte array to fill with random bytes</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the byte array is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Random#nextBytes}}

## 参见

- {{Jref java.util.Random#doubles}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Random#ints}} —— 同类的方法，放在一起看更清楚
- [`Random`](../index.md) —— 这个类型的全部成员