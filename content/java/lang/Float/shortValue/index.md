---
title: shortValue()
compat: java.lang.Float#shortValue
---

# shortValue()

```java
public short shortValue()
```

## 描述

`Float` 的 **`shortValue()`** 把包装的 `float` 值按收窄基本类型转换（narrowing primitive conversion）转成 `short`。转换过程不会抛出异常。

因此结果不一定落在原数值附近：`40000f` 先变成 `int` 的 `40000`，再截低 16 位得到 `-25536`；`+Infinity` 先饱和成 `Integer.MAX_VALUE`，再截成 `-1`。

## 返回值

返回 `this` 所表示的 `float` 值转换成的 `short`。按 JLS 5.1.3，浮点到 `short` 的收窄转换分两步：

1. 先按浮点到 `int` 的规则转成 `int`：`NaN` 得 `0`，超出 `int` 范围（含正负无穷大）饱和到 `Integer.MAX_VALUE` 或 `Integer.MIN_VALUE`，其余向零截断；
2. 再把得到的 `int` 收窄成 `short`，只保留低 16 位（按 2 的 16 次方取模）。

## 示例

**short 范围内外的数值**

<!-- doctest java/lang/Float/FloatJob033.java#shortValue-basic -->
```java
System.out.println("new Float(123.99f).shortValue() = " + new Float(123.99f).shortValue());
// => new Float(123.99f).shortValue() = 123
System.out.println("new Float(-123.99f).shortValue() = " + new Float(-123.99f).shortValue());
// => new Float(-123.99f).shortValue() = -123
System.out.println("new Float(32767f).shortValue() = " + new Float(32767f).shortValue());
// => new Float(32767f).shortValue() = 32767
```
<!-- /doctest -->

`123.99f` 向零截断成 `123`；`32767f` 正好是 `Short.MAX_VALUE`。

**NaN、无穷大与回绕**

<!-- doctest java/lang/Float/FloatJob033.java#shortValue-special -->
```java
System.out.println("NaN -> " + Float.valueOf(Float.NaN).shortValue());
// => NaN -> 0
System.out.println("POSITIVE_INFINITY -> " + Float.valueOf(Float.POSITIVE_INFINITY).shortValue());
// => POSITIVE_INFINITY -> -1
System.out.println("NEGATIVE_INFINITY -> " + Float.valueOf(Float.NEGATIVE_INFINITY).shortValue());
// => NEGATIVE_INFINITY -> 0
System.out.println("40000f -> " + Float.valueOf(40000f).shortValue());
// => 40000f -> -25536
System.out.println("-40000f -> " + Float.valueOf(-40000f).shortValue());
// => -40000f -> 25536
```
<!-- /doctest -->

`NaN` 得 `0`；`40000f` 超出 `short` 范围后按低 16 位回绕成 `-25536`；两个无穷大先饱和到 `Integer.MAX_VALUE` 或 `Integer.MIN_VALUE`，再分别截成 `-1` 和 `0`。需要按数值大小饱和时用 `intValue()` 或 `longValue()` 再自行处理。

## 版本兼容性

{{Compat java.lang.Float#shortValue}}

## 参见

- {{Jref java.lang.Float#intValue}}：收窄到 `int`
- {{Jref java.lang.Float#byteValue}}：同样先转 `int` 再截低 8 位
- {{Jref java.lang.Float#longValue}}：收窄到 `long`
- [`Float`](../index.md)：这个类型的全部成员
