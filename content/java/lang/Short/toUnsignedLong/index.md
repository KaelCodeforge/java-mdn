---
title: toUnsignedLong()
compat: java.lang.Short#toUnsignedLong
---

# toUnsignedLong()

```java
public static long toUnsignedLong(short value)
```

## 描述

`Short` 的静态方法 **`toUnsignedLong(short)`** 把参数按无符号转换得到 `long`：结果的高 48 位全为 0，低 16 位与参数的位模式相同。它等价于 `((long) value) & 0xFFFFL`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要按无符号数转换为 <code>long</code> 的值。</dd>
</dl>

## 返回值

返回 `long`。零和正的 `short` 映射为数值相同的 `long`；负的 `short` 映射为原值加 2<sup>16</sup> 的结果，范围落在 `32768L` 到 `65535L`。例如 `-1` 变成 `65535L`，`MIN_VALUE`（`-32768`）变成 `32768L`。

## 示例

<!-- doctest java/lang/Short/ShortJob046.java#toUnsignedLong-basic -->
```java
System.out.println("toUnsignedLong((short) -1) = " + Short.toUnsignedLong((short) -1));
// => toUnsignedLong((short) -1) = 65535
System.out.println("toUnsignedLong(Short.MIN_VALUE) = " + Short.toUnsignedLong(Short.MIN_VALUE));
// => toUnsignedLong(Short.MIN_VALUE) = 32768
System.out.println("toUnsignedLong((short) 32767) = " + Short.toUnsignedLong((short) 32767));
// => toUnsignedLong((short) 32767) = 32767
System.out.println("结果类型: " + ((Object) Short.toUnsignedLong((short) -1)).getClass().getSimpleName());
// => 结果类型: Long
System.out.println("等于 value & 0xFFFFL: " + (Short.toUnsignedLong((short) -1) == ((short) -1 & 0xFFFFL)));
// => 等于 value & 0xFFFFL: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Short#toUnsignedLong}}

## 参见

- {{Jref java.lang.Short#toUnsignedInt}} —— 按无符号数转成 `int`
- {{Jref java.lang.Short#longValue}} —— 按有符号数拓宽为 `long`
- [`Short`](../index.md) —— 这个类型的全部成员
