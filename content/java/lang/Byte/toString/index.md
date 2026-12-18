---
title: toString()
compat: java.lang.Byte#toString
---

# toString()

`Byte` 的 **`toString`** 有两个重载：实例方法返回当前对象的十进制字符串，静态方法把指定的 `byte` 转成十进制字符串（假定进制为 10）。

```java
public String toString()
public static String toString(byte value)
```

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要转换成字符串的 <code>byte</code> 值（仅静态重载有）。</dd>
</dl>

## 返回值

返回 `String`，按有符号十进制表示该数值，不带多余前导零。实例方法的结果等价于 `toString(byteValue())`：`-128` 转成 `"-128"`，`0` 转成 `"0"`，`127` 转成 `"127"`。

## 示例

<!-- doctest java/lang/Byte/ByteJob049.java#toString-basic -->
```java
Byte ts = Byte.valueOf((byte) -123);
System.out.println("ts.toString() = " + ts.toString());
// => ts.toString() = -123
System.out.println("Byte.toString((byte) 127) = " + Byte.toString((byte) 127));
// => Byte.toString((byte) 127) = 127
System.out.println("Byte.toString(Byte.MIN_VALUE) = " + Byte.toString(Byte.MIN_VALUE));
// => Byte.toString(Byte.MIN_VALUE) = -128
System.out.println("Byte.toString((byte) 0) = " + Byte.toString((byte) 0));
// => Byte.toString((byte) 0) = 0
System.out.println("字符串拼接自动调用 toString: " + ("值=" + ts));
// => 字符串拼接自动调用 toString: 值=-123
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Byte#toString, java.lang.Byte#toString-byte}}

## 参见

- {{Jref java.lang.Byte#parseByte-String}} —— 反向解析字符串
- {{Jref java.lang.Byte#decode}} —— 支持多种进制的字符串解码
- [`Byte`](../index.md) —— 这个类型的全部成员
