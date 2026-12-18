---
title: removeRange()
compat: java.util.Vector#removeRange
generated: true
---

# removeRange()

`Vector` 的 `removeRange` 是实例方法，接收 2 个参数。

```java
protected void removeRange(int value, int other)
```

> 规范原文：Removes from this list all of the elements whose index is between fromIndex, inclusive, and toIndex, exclusive. Shifts any succeeding elements to the left (reduces their index). This call shortens the list by (toIndex - fromIndex) elements. (If toIndex==fromIndex, this operation has no effect.)

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>other</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#removeRange}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员