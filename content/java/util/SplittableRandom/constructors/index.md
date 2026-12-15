---
title: SplittableRandom(...)
compat: java.util.SplittableRandom#constructors
generated: true
---

# SplittableRandom(...)

`SplittableRandom` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public SplittableRandom()
public SplittableRandom(long seed)
```

> 规范原文：Creates a new SplittableRandom instance that is likely to generate sequences of values that are statistically independent of those of any other instances in the current program; and may, and typically does, vary across program invocations

> 其余重载：Creates a new SplittableRandom instance using the specified initial seed. SplittableRandom instances created with the same seed in the same program generate identical sequences of values

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>seed</code></dt>
<dd>the initial seed</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.SplittableRandom#SplittableRandom, java.util.SplittableRandom#SplittableRandom-long}}

## 参见

- {{Jref java.util.SplittableRandom#doubles}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.SplittableRandom#ints}} —— 同类的方法，放在一起看更清楚
- [`SplittableRandom`](../index.md) —— 这个类型的全部成员