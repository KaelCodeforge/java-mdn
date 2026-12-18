---
title: toUnsignedInt()
compat: java.lang.Short#toUnsignedInt
---

# toUnsignedInt()

```java
public static int toUnsignedInt(short value)
```

## 描述

`Short` 的静态方法 **`toUnsignedInt(short)`** 把参数按无符号转换得到 `int`：结果的高 16 位全为 0，低 16 位与参数的位模式相同。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要按无符号数转换为 <code>int</code> 的值。</dd>
</dl>

## 返回值

返回 `int`。零和正的 `short` 映射为数值相同的 `int`；负的 `short` 映射为原值加 2<sup>16</sup> 的结果，范围落在 `32768` 到 `65535`。例如 `-1` 变成 `65535`，`MIN_VALUE`（`-32768`）变成 `32768`。它等价于 `((int) value) & 0xFFFF`。

## 示例

<!-- doctest java/lang/Short/ShortJob046.java#toUnsignedInt-basic -->
```java
System.out.println("toUnsignedInt((short) -1) = " + Short.toUnsignedInt((short) -1));
// => toUnsignedInt((short) -1) = 65535
System.out.println("toUnsignedInt(Short.MIN_VALUE) = " + Short.toUnsignedInt(Short.MIN_VALUE));
// => toUnsignedInt(Short.MIN_VALUE) = 32768
System.out.println("toUnsignedInt((short) 32767) = " + Short.toUnsignedInt((short) 32767));
// => toUnsignedInt((short) 32767) = 32767
System.out.println("toUnsignedInt((short) 0) = " + Short.toUnsignedInt((short) 0));
// => toUnsignedInt((short) 0) = 0
System.out.println("对比普通拓宽 (int) (short) -1 = " + (int) (short) -1);
// => 对比普通拓宽 (int) (short) -1 = -1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Short#toUnsignedInt}}

## 参见

- {{Jref java.lang.Short#toUnsignedLong}} —— 按无符号数转成 `long`
- {{Jref java.lang.Short#intValue}} —— 按有符号数拓宽为 `int`
- [`Short`](../index.md) —— 这个类型的全部成员
