---
title: equals()
compat: java.util.OptionalLong#equals
generated: true
---

# equals()

`OptionalLong` 的 `equals` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean equals(Object object)
```

> 规范原文：Indicates whether some other object is "equal to" this OptionalLong. The other object is considered equal if: &lt;ul&gt; &lt;li&gt;it is also an OptionalLong and; &lt;li&gt;both instances have no value present or; &lt;li&gt;the present values are "equal to" each other via ==. &lt;/ul&gt;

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

{{Compat java.util.OptionalLong#equals}}

## 参见

- {{Jref java.util.OptionalLong#empty}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.OptionalLong#getAsLong}} —— 同类的方法，放在一起看更清楚
- [`OptionalLong`](../index.md) —— 这个类型的全部成员