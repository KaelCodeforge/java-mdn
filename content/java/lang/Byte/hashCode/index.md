---
title: hashCode()
compat: java.lang.Byte#hashCode
generated: true
---

# hashCode()

`Byte` 的 `hashCode` 是实例方法，不接收参数，返回 `int`，共 2 个重载。

```java
public int hashCode()
public static int hashCode(byte value)
```

> 规范原文：Returns a hash code for this Byte; equal to the result of invoking intValue()

> 其余重载：Returns a hash code for a byte value; compatible with Byte.hashCode()

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the value to hash</dd>
</dl>

## 返回值

- a hash code value for this Byte
- a hash code value for a byte value

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Byte#hashCode, java.lang.Byte#hashCode-byte}}

## 参见

- {{Jref java.lang.Byte#byteValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Byte#compare}} —— 同类的方法，放在一起看更清楚
- [`Byte`](../index.md) —— 这个类型的全部成员