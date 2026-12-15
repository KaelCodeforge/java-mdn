---
title: Random(...)
compat: java.util.Random#constructors
generated: true
---

# Random(...)

`Random` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public Random()
public Random(long seed)
```

> 规范原文：The internal state associated with this pseudorandom number generator. (The specs for the methods in this class describe the ongoing computation of this value.)

> 其余重载：Creates a new random number generator using a single long seed. The seed is the initial value of the internal state of the pseudorandom number generator which is maintained by method #next. The invocation new Random(seed) is equivalent to: &lt;pre&gt; Random rnd = new Random(); rnd.setSeed(seed);&lt…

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

{{Compat java.util.Random#Random, java.util.Random#Random-long}}

## 参见

- {{Jref java.util.Random#doubles}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Random#ints}} —— 同类的方法，放在一起看更清楚
- [`Random`](../index.md) —— 这个类型的全部成员