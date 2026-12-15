---
title: hashCode()
compat: java.lang.Float#hashCode
generated: true
---

# hashCode()

`Float` 的 `hashCode` 是实例方法，不接收参数，返回 `int`，共 2 个重载。

```java
public int hashCode()
public static int hashCode(float value)
```

> 规范原文：Returns a hash code for this Float object. The result is the integer bit representation, exactly as produced by the method #floatToIntBits(float), of the primitive float value represented by this Float object

> 其余重载：Returns a hash code for a float value; compatible with Float.hashCode()

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the value to hash</dd>
</dl>

## 返回值

- a hash code value for this object
- a hash code value for a float value

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Float#hashCode, java.lang.Float#hashCode-float}}

## 参见

- {{Jref java.lang.Float#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Float#compare}} —— 同类的方法，放在一起看更清楚
- [`Float`](../index.md) —— 这个类型的全部成员