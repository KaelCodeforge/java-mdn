---
title: hashCode()
compat: java.lang.Boolean#hashCode
generated: true
---

# hashCode()

`Boolean` 的 `hashCode` 是实例方法，不接收参数，返回 `int`，共 2 个重载。

```java
public int hashCode()
public static int hashCode(boolean value)
```

> 规范原文：Returns a hash code for this Boolean object

> 其余重载：Returns a hash code for a boolean value; compatible with Boolean.hashCode()

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the value to hash</dd>
</dl>

## 返回值

- the integer 1231 if this object represents true; returns the integer 1237 if this object represents false
- a hash code value for a boolean value

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Boolean#hashCode, java.lang.Boolean#hashCode-boolean}}

## 参见

- {{Jref java.lang.Boolean#booleanValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Boolean#compare}} —— 同类的方法，放在一起看更清楚
- [`Boolean`](../index.md) —— 这个类型的全部成员