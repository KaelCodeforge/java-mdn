---
title: MIN_VALUE
compat: java.lang.Short#MIN_VALUE
---

# MIN_VALUE

```java
public static final short MIN_VALUE
```

## 描述

`Short` 的 **`MIN_VALUE`** 常量保存 `short` 能表示的最小值，即 -2<sup>15</sup>，等于 `-32768`。

## 字段值

类型 `short`，值为 `-32768`。标记为 `static final`，属于类本身，是编译期常量。它比正数一侧的绝对值大 1：`-32768` 没有对应的正 `short` 值。

`short` 的算术会回绕：`MIN_VALUE - 1` 以 `int` 计算得到 `-32769`，强转回 `short` 后变成 `MAX_VALUE`。由于 `Math.abs` 接收 `int`，`Math.abs((int) MIN_VALUE)` 得到 `32768`，再强转回 `short` 仍是 `-32768`。

## 示例

<!-- doctest java/lang/Short/ShortJob046.java#MIN_VALUE-basic -->
```java
System.out.println("Short.MIN_VALUE = " + Short.MIN_VALUE);
// => Short.MIN_VALUE = -32768
short wrappedMin = (short) (Short.MIN_VALUE - 1);
System.out.println("(short) (MIN_VALUE - 1) = " + wrappedMin);
// => (short) (MIN_VALUE - 1) = 32767
System.out.println("回绕后等于 MAX_VALUE: " + (wrappedMin == Short.MAX_VALUE));
// => 回绕后等于 MAX_VALUE: true
System.out.println("Math.abs((int) MIN_VALUE) = " + Math.abs((int) Short.MIN_VALUE));
// => Math.abs((int) MIN_VALUE) = 32768
System.out.println("(short) Math.abs(MIN_VALUE) = " + (short) Math.abs(Short.MIN_VALUE));
// => (short) Math.abs(MIN_VALUE) = -32768
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Short#MIN_VALUE}}

## 参见

- {{Jref java.lang.Short#MAX_VALUE}} —— `short` 的最大值
- {{Jref java.lang.Short#toUnsignedInt}} —— 把 `MIN_VALUE` 按无符号数解释
- [`Short`](../index.md) —— 这个类型的全部成员
