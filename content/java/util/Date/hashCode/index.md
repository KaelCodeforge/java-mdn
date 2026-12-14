---
title: hashCode()
compat: java.util.Date#hashCode
generated: true
---

# hashCode()

`Date` 的 `hashCode` 是实例方法，不接收参数，返回 `int`。

```java
public int hashCode()
```

> 规范原文：Returns a hash code value for this object. The result is the exclusive OR of the two halves of the primitive long value returned by the Date#getTime method. That is, the hash code is the value of the expression: &lt;blockquote&gt;&lt;pre&gt;(int)(this.getTime()^(this.getTime() &gt;&gt;&gt; 32)) &lt;/pre&gt;&lt;/blockquote&gt;

## 返回值

a hash code value for this object

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Date#hashCode}}

## 参见

- {{Jref java.util.Date#UTC}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Date#after}} —— 同类的方法，放在一起看更清楚
- [`Date`](../index.md) —— 这个类型的全部成员