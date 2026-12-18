---
title: longValue()
compat: java.lang.Float#longValue
---

# longValue()

```java
public long longValue()
```

## 描述

`Float` 的 **`longValue()`** 把包装的 `float` 值按收窄基本类型转换（narrowing primitive conversion）转成 `long`。转换过程不会抛出异常，结果始终是一个普通的 `long`。

## 返回值

返回 `this` 所表示的 `float` 值转换成的 `long`。转换规则按 JLS 5.1.3 的浮点到整数收窄转换：

- `NaN` 转成 `0L`；
- 数值超出 `long` 范围（包括正、负无穷大）时饱和到 `Long.MAX_VALUE` 或 `Long.MIN_VALUE`；
- 其余情况向零截断小数部分，只保留整数部分。

## 示例

**普通数值向零截断**

<!-- doctest java/lang/Float/FloatJob033.java#longValue-basic -->
```java
System.out.println("new Float(12345.99f).longValue() = " + new Float(12345.99f).longValue());
// => new Float(12345.99f).longValue() = 12345
System.out.println("new Float(-12345.99f).longValue() = " + new Float(-12345.99f).longValue());
// => new Float(-12345.99f).longValue() = -12345
System.out.println("new Float(1e15f).longValue() = " + new Float(1e15f).longValue());
// => new Float(1e15f).longValue() = 999999986991104
```
<!-- /doctest -->

`12345.99f` 变成 `12345`，`-12345.99f` 变成 `-12345`。注意 `float` 只有约 7 位有效数字，`1e15f` 在转成 `long` 之前就已经是近似值 `999999986991104`，所以结果不是整整齐齐的 `1000000000000000`。

**NaN、无穷大与溢出饱和**

<!-- doctest java/lang/Float/FloatJob033.java#longValue-special -->
```java
System.out.println("NaN -> " + Float.valueOf(Float.NaN).longValue());
// => NaN -> 0
System.out.println("POSITIVE_INFINITY -> " + Float.valueOf(Float.POSITIVE_INFINITY).longValue());
// => POSITIVE_INFINITY -> 9223372036854775807
System.out.println("NEGATIVE_INFINITY -> " + Float.valueOf(Float.NEGATIVE_INFINITY).longValue());
// => NEGATIVE_INFINITY -> -9223372036854775808
System.out.println("1e30f -> " + Float.valueOf(1e30f).longValue());
// => 1e30f -> 9223372036854775807
System.out.println("-1e30f -> " + Float.valueOf(-1e30f).longValue());
// => -1e30f -> -9223372036854775808
```
<!-- /doctest -->

`NaN` 得到 `0L`，超出 `long` 范围的有限值与两个无穷大分别饱和到 `Long.MAX_VALUE` 和 `Long.MIN_VALUE`。

## 版本兼容性

{{Compat java.lang.Float#longValue}}

## 参见

- {{Jref java.lang.Float#intValue}}：收窄到 `int`
- {{Jref java.lang.Float#doubleValue}}：拓宽到 `double`
- {{Jref java.lang.Float#shortValue}}：收窄到 `short`
- [`Float`](../index.md)：这个类型的全部成员
