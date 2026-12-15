---
title: hashCode()
compat: java.lang.Double#hashCode
generated: true
---

# hashCode()

`Double` 的 `hashCode` 是实例方法，不接收参数，返回 `int`，共 2 个重载。

```java
public int hashCode()
public static int hashCode(double value)
```

> 规范原文：Returns a hash code for this Double object. The result is the exclusive OR of the two halves of the long integer bit representation, exactly as produced by the method #doubleToLongBits(double), of the primitive double value represented by this Double object. That is, the hash code is the value of the expression: &lt;blockquote&gt; (int)(v^(v&gt;&gt;&gt;32)) &lt;/blockquote&gt; where v is defined b…

> 其余重载：Returns a hash code for a double value; compatible with Double.hashCode()

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the value to hash</dd>
</dl>

## 返回值

- a hash code value for this object
- a hash code value for a double value

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Double#hashCode, java.lang.Double#hashCode-double}}

## 参见

- {{Jref java.lang.Double#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Double#compare}} —— 同类的方法，放在一起看更清楚
- [`Double`](../index.md) —— 这个类型的全部成员