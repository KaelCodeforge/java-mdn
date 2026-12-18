---
title: next()
compat: java.util.Random#next
generated: true
---

# next()

`Random` 的 `next` 是实例方法，接收 1 个参数，返回 `int`。

```java
protected int next(int bits)
```

> 规范原文：Generates the next pseudorandom number. Subclasses should override this, as this is used by all other methods. The general contract of next is that it returns an int value and if the argument bits is between 1 and 32 (inclusive), then that many low-order bits of the returned value will be (approximately) independently chosen bit values, each of which is (approximately) equally likely to be 0 or 1.…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>bits</code></dt>
<dd>random bits</dd>
</dl>

## 返回值

the next pseudorandom value from this random number generator's sequence

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Random#next}}

## 参见

- {{Jref java.util.Random#doubles}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Random#ints}} —— 同类的方法，放在一起看更清楚
- [`Random`](../index.md) —— 这个类型的全部成员