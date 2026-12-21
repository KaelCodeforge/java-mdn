---
title: floatValue()
compat: java.lang.Long#floatValue
---

# floatValue()

```java
public float floatValue()
```

## 描述

返回这个 `Long` 的值经过**拓宽基本类型转换**后的 `float`。`float` 只有 24 位有效尾数，绝对值超过 2 的 24 次方的整数可能被舍入。

小数值原样保留（`42.0f`）；超出尾数精度的大整数会丢失低位，例如 `(1L << 24) + 1` 转换成 `float` 后与 `1L << 24` 的转换结果相同，都是 `1.6777216E7`；`Long.MAX_VALUE` 转为 `9.223372E18`。转换是拓宽转换，不会抛异常。

## 返回值

返回 `float`，等于 `(float) longValue()`；精度有限，绝对值超过 2 的 24 次方的整数可能被舍入。

## 示例

<!-- doctest java/lang/Long/LongJob24.java#floatValue-basic -->
```java
System.out.println("Long.valueOf(42L).floatValue() = " + Long.valueOf(42L).floatValue());
// => Long.valueOf(42L).floatValue() = 42.0
System.out.println("Long.MAX_VALUE 转 float = " + Long.valueOf(Long.MAX_VALUE).floatValue());
// => Long.MAX_VALUE 转 float = 9.223372E18
float rounded = Long.valueOf((1L << 24) + 1).floatValue();
System.out.println("(1L << 24) + 1 转 float = " + rounded);
// => (1L << 24) + 1 转 float = 1.6777216E7
System.out.println("和 (float) (1L << 24) 相等: " + (rounded == (float) (1L << 24)));
// => 和 (float) (1L << 24) 相等: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#floatValue}}

## 参见

- {{Jref java.lang.Long#doubleValue}}：转为 `double`，精度更高
- {{Jref java.lang.Long#longValue}}：取 `long` 值
- {{Jref java.lang.Long#intValue}}：窄化为 `int`
- [`Long`](../index.md)：这个类型的全部成员
