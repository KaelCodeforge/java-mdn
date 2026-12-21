---
title: StrictMath
compat: java.lang.StrictMath
---

# StrictMath

**`StrictMath`** 提供与 `Math` 相同的基本数值运算方法（指数、对数、平方根、三角函数等），但对其中一部分函数定义了**可复现的精确结果**：在所有平台上必须逐位一致。

## 描述

`StrictMath` 是 `final` 类，构造器私有，全部成员都是静态的，不能实例化。它的方法集合、参数与返回值的语义都和 `Math` 一致，区别在于实现约束。

```java
public final class StrictMath
```

为了保证 Java 程序的可移植性，这类数值函数的结果必须与某些已发布的算法产生的结果相同。这些算法来自 netlib 网络库中的 fdlibm（Freely Distributable Math Library，可自由分发的数学库），原作用 C 语言写成，执行其中的浮点运算时遵循 Java 浮点算术规则。Java 数学库以 fdlibm 5.3 版本为准；当 fdlibm 对同一个函数（如 `acos`）给出多种定义时，采用“IEEE 754 core function”版本（该版本位于文件名以字母 `e` 开头的文件中）。需要 fdlibm 语义的方法有：`sin`、`cos`、`tan`、`asin`、`acos`、`atan`、`exp`、`log`、`log10`、`cbrt`、`atan2`、`pow`、`sinh`、`cosh`、`tanh`、`hypot`、`expm1`、`log1p`。

平台对 `int` 和 `long` 使用有符号二进制补码整数算术。开发者应选择合适的原生类型，使算术运算稳定地产生正确结果，必要时避免溢出。对于 `int` 或 `long` 尺寸的运算且需要检测溢出的场景，{{Jref java.lang.StrictMath#addExact}}、{{Jref java.lang.StrictMath#subtractExact}}、{{Jref java.lang.StrictMath#multiplyExact}}、{{Jref java.lang.StrictMath#toIntExact}} 会在结果溢出时抛 `ArithmeticException`。除法、绝对值、自增、自减、取负等运算只在特定的最大值或最小值处溢出，应按情况与最小值或最大值比较后处理。

常用常量有 {{Jref java.lang.StrictMath#E}} 和 {{Jref java.lang.StrictMath#PI}}；取整与取余相关方法有 `ceil`、`floor`、`rint`、`round`、`floorDiv`、`floorMod`、`IEEEremainder`；符号与浮点结构相关方法有 `abs`、`max`、`min`、`copySign`、`signum`、`ulp`、`getExponent`、`scalb`、`nextAfter`、`nextUp`、`nextDown`。

## 示例

**常量与基本调用**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#class-overview -->
```java
System.out.println("StrictMath.E  -> " + StrictMath.E);
// => StrictMath.E  -> 2.718281828459045
System.out.println("StrictMath.PI -> " + StrictMath.PI);
// => StrictMath.PI -> 3.141592653589793
System.out.println("StrictMath.abs(-3.5) -> " + StrictMath.abs(-3.5));
// => StrictMath.abs(-3.5) -> 3.5
System.out.println("StrictMath.max(2, 5) -> " + StrictMath.max(2, 5));
// => StrictMath.max(2, 5) -> 5
System.out.println("与 Math 一致: sin(0.5) -> " + StrictMath.sin(0.5));
// => 与 Math 一致: sin(0.5) -> 0.479425538604203
```
<!-- /doctest -->

{{Members java.lang.StrictMath}}

## 版本兼容性

{{Compat java.lang.StrictMath}}

{{MemberCompat java.lang.StrictMath}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`Math`](../Math/index.md) —— 接口相同的同族类
- [`StrictMath` 成员一览](#api-methods)
