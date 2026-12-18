---
title: hashCode()
compat: java.lang.Byte#hashCode
---

# hashCode()

```java
public int hashCode()
public static int hashCode(byte value)
```

## 描述

`Byte` 的 **`hashCode`** 有两个重载：实例方法返回当前对象的哈希值，静态方法返回指定 `byte` 值的哈希值，两者结果一致。

因此负数 `byte` 的哈希值也是负数；相等（`equals` 为 `true`）的两个 `Byte` 对象哈希值必然相同。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要计算哈希值的 <code>byte</code> 值（仅静态重载有）。</dd>
</dl>

## 返回值

返回 `int`，就是该 `byte` 数值本身：实例方法的结果等于 `intValue()`，静态方法的结果等于 `(int) value`。

## 示例

<!-- doctest java/lang/Byte/ByteJob049.java#hashCode-basic -->
```java
Byte h1 = Byte.valueOf((byte) 123);
Byte h2 = new Byte((byte) 123);
System.out.println("h1.hashCode() = " + h1.hashCode());
// => h1.hashCode() = 123
System.out.println("h2.hashCode() = " + h2.hashCode());
// => h2.hashCode() = 123
System.out.println("Byte.hashCode((byte) 123) = " + Byte.hashCode((byte) 123));
// => Byte.hashCode((byte) 123) = 123
System.out.println("相等对象哈希相同: " + (h1.hashCode() == h2.hashCode()));
// => 相等对象哈希相同: true
System.out.println("与 intValue() 一致: " + (h1.hashCode() == h1.intValue()));
// => 与 intValue() 一致: true
System.out.println("负数的哈希值就是它本身: " + Byte.valueOf((byte) -7).hashCode());
// => 负数的哈希值就是它本身: -7
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Byte#hashCode, java.lang.Byte#hashCode-byte}}

## 参见

- {{Jref java.lang.Byte#equals}} —— 与哈希配套的相等判断
- {{Jref java.lang.Byte#intValue}} —— `hashCode()` 的数值来源
- [`Byte`](../index.md) —— 这个类型的全部成员
