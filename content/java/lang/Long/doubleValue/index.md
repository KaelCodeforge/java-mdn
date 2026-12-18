---
title: doubleValue()
compat: java.lang.Long#doubleValue
---

# doubleValue()

```java
public double doubleValue()
```

## 描述

返回这个 `Long` 的值经过**拓宽基本类型转换**后的 `double`。所有 `long` 值都能表示成 `double`，但 `double` 只有 53 位尾数精度，绝对值超过 2 的 53 次方的整数可能被舍入。

小数值不受影响（`42.0`、`-7.0`）；很大或很小的整数可能丢失低位精度，例如 `Long.MAX_VALUE` 转换成 `double` 会舍入到 `9.223372036854776E18`（即 2 的 63 次方），与 `Long.MAX_VALUE - 1` 转出的结果相等。转换不会抛异常，也不会溢出成无穷大。

## 返回值

返回 `double`，等于 `(double) longValue()`；精度有限，绝对值超过 2 的 53 次方的整数可能被舍入。

## 示例

<!-- doctest java/lang/Long/LongJob24.java#doubleValue-basic -->
```java
System.out.println("Long.valueOf(42L).doubleValue() = " + Long.valueOf(42L).doubleValue());
// => Long.valueOf(42L).doubleValue() = 42.0
System.out.println("Long.valueOf(-7L).doubleValue() = " + Long.valueOf(-7L).doubleValue());
// => Long.valueOf(-7L).doubleValue() = -7.0
System.out.println("Long.MAX_VALUE 转 double = " + Long.valueOf(Long.MAX_VALUE).doubleValue());
// => Long.MAX_VALUE 转 double = 9.223372036854776E18
System.out.println("超出精度后 MAX 与 MAX-1 转 double 相等: " + (Long.valueOf(Long.MAX_VALUE).doubleValue() == Long.valueOf(Long.MAX_VALUE - 1).doubleValue()));
// => 超出精度后 MAX 与 MAX-1 转 double 相等: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#doubleValue}}

## 参见

- {{Jref java.lang.Long#floatValue}}：转为 `float`，精度更低
- {{Jref java.lang.Long#longValue}}：取 `long` 值
- {{Jref java.lang.Long#intValue}}：窄化为 `int`
- [`Long`](../index.md)：这个类型的全部成员
