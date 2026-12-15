---
title: equals()
compat: java.util.Optional#equals
generated: true
---

# equals()

都有值且值 equals 才算相等，空只等于空

`Optional` 的 `equals` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean equals(Object object)
```

> 规范原文：Indicates whether some other object is "equal to" this Optional. The other object is considered equal if: &lt;ul&gt; &lt;li&gt;it is also an Optional and; &lt;li&gt;both instances have no value present or; &lt;li&gt;the present values are "equal to" each other via equals(). &lt;/ul&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>object</code></dt>
<dd>an object to be tested for equality</dd>
</dl>

## 返回值

{code true} if the other object is "equal to" this object otherwise false

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Optional#equals}}

## 参见

- {{Jref java.util.Optional#empty}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Optional#filter}} —— 同类的方法，放在一起看更清楚
- [`Optional`](../index.md) —— 这个类型的全部成员