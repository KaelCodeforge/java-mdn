---
title: hashCode()
compat: java.lang.Long#hashCode
generated: true
---

# hashCode()

`Long` 的 `hashCode` 是实例方法，不接收参数，返回 `int`，共 2 个重载。

```java
public int hashCode()
public static int hashCode(long value)
```

> 规范原文：Returns a hash code for this Long. The result is the exclusive OR of the two halves of the primitive long value held by this Long object. That is, the hashcode is the value of the expression: &lt;blockquote&gt; (int)(this.longValue()^(this.longValue()&gt;&gt;&gt;32)) &lt;/blockquote&gt;

> 其余重载：Returns a hash code for a long value; compatible with Long.hashCode()

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the value to hash</dd>
</dl>

## 返回值

- a hash code value for this object
- a hash code value for a long value

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Long#hashCode, java.lang.Long#hashCode-long}}

## 参见

- {{Jref java.lang.Long#bitCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Long#byteValue}} —— 同类的方法，放在一起看更清楚
- [`Long`](../index.md) —— 这个类型的全部成员