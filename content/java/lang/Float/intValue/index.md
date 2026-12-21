---
title: intValue()
compat: java.lang.Float#intValue
---

# intValue()

```java
public int intValue()
```

## 描述

`Float` 的 **`intValue()`** 把包装的 `float` 值按收窄基本类型转换（narrowing primitive conversion）转成 `int`。转换过程不会抛出异常，结果始终是一个普通的 `int`。

## 返回值

返回 `this` 所表示的 `float` 值转换成的 `int`。转换规则按 JLS 5.1.3 的浮点到整数收窄转换：

- `NaN` 转成 `0`；
- 数值超出 `int` 范围（包括正、负无穷大）时饱和到 `Integer.MAX_VALUE` 或 `Integer.MIN_VALUE`；
- 其余情况向零截断小数部分，只保留整数部分；负零也转成 `0`。

## 示例

**普通数值向零截断**

<!-- doctest java/lang/Float/FloatJob033.java#intValue-basic -->
```java
System.out.println("new Float(3.99f).intValue() = " + new Float(3.99f).intValue());
// => new Float(3.99f).intValue() = 3
System.out.println("new Float(-3.99f).intValue() = " + new Float(-3.99f).intValue());
// => new Float(-3.99f).intValue() = -3
System.out.println("new Float(42f).intValue() = " + new Float(42f).intValue());
// => new Float(42f).intValue() = 42
System.out.println("new Float(\"-7.5\").intValue() = " + new Float("-7.5").intValue());
// => new Float("-7.5").intValue() = -7
```
<!-- /doctest -->

正数 `3.99f` 截成 `3`，负数 `-3.99f` 截成 `-3`，方向都是朝零而不是向下取整。

**NaN、无穷大与溢出饱和**

<!-- doctest java/lang/Float/FloatJob033.java#intValue-special -->
```java
System.out.println("NaN -> " + Float.valueOf(Float.NaN).intValue());
// => NaN -> 0
System.out.println("POSITIVE_INFINITY -> " + Float.valueOf(Float.POSITIVE_INFINITY).intValue());
// => POSITIVE_INFINITY -> 2147483647
System.out.println("NEGATIVE_INFINITY -> " + Float.valueOf(Float.NEGATIVE_INFINITY).intValue());
// => NEGATIVE_INFINITY -> -2147483648
System.out.println("1e20f -> " + Float.valueOf(1e20f).intValue());
// => 1e20f -> 2147483647
System.out.println("-1e20f -> " + Float.valueOf(-1e20f).intValue());
// => -1e20f -> -2147483648
System.out.println("0.0f -> " + Float.valueOf(0.0f).intValue());
// => 0.0f -> 0
System.out.println("-0.0f -> " + Float.valueOf(-0.0f).intValue());
// => -0.0f -> 0
```
<!-- /doctest -->

`NaN` 得到 `0`，两个无穷大和超出 `int` 范围的有限值都饱和到 `int` 的边界值，而不是回绕成一个看似随机的数。

## 版本兼容性

{{Compat java.lang.Float#intValue}}

## 参见

- {{Jref java.lang.Float#longValue}}：收窄到 `long`，边界换成 `long` 的范围
- {{Jref java.lang.Float#doubleValue}}：拓宽到 `double`
- {{Jref java.lang.Float#shortValue}}：先按同样规则转成 `int`，再截取低 16 位
- [`Float`](../index.md)：这个类型的全部成员
