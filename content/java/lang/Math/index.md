---
title: Math
compat: java.lang.Math
---

# Math

**`Math`** 是基本数值运算的静态工具类：指数、对数、平方根、三角函数，以及带溢出检查的整数运算等；所有成员都是 `static`，不能实例化。

## 描述

`Math` 收录了进行基本数值运算的方法，例如初等指数、对数、平方根和三角函数。

```java
public final class Math
```

它是 `final` 类，构造器私有，不能 `new Math()`；所有常量（{{Jref java.lang.Math#E}}、{{Jref java.lang.Math#PI}}）和方法都通过 `Math.xxx(...)` 以静态方式访问。

### 与 StrictMath 的关系

与 `StrictMath` 的某些数值方法不同，`Math` 中等价函数的实现**不要求逐位返回相同的结果**。放宽这一要求是为了允许在不要求严格可复现的场合使用性能更好的实现。默认情况下，`Math` 的许多方法只是调用 `StrictMath` 的对应方法；运行时或代码生成器可以利用平台相关的本地库或微处理器指令提供更高性能的实现，但这些实现仍然必须符合 `Math` 的规范。

### 数值精度：ulp 与半单调

`Math` 浮点方法的实现质量由两个性质衡量：返回结果的精度，以及方法的单调性。精度用 **ulp**（unit in the last place，最后一位的单位）度量：对给定的浮点格式，某个实数值的 ulp 是夹住该实数值的两个相邻浮点值之间的距离。评价一个方法整体的精度时，所说的 ulp 数量是它在所有参数上最坏情况的误差。若一个方法的误差总是小于 0.5 ulp，它总是返回最接近精确结果的浮点数，称为**正确舍入**（correctly rounded）。正确舍入通常是浮点近似能达到的最佳效果，但许多浮点方法难以做到；因此 `Math` 对部分方法允许更大的误差上界，如 1 或 2 ulp。粗略地说，误差上界为 1 ulp 时，如果精确结果本身是可表示的浮点数，就应直接返回它，否则可以返回夹住精确结果的两个浮点值中的任意一个（精确结果绝对值很大时，这两个端点之一可能是无穷大）。

除了单个参数上的精度，不同参数之间的相对关系同样重要。因此多数误差超过 0.5 ulp 的方法都要求**半单调**（semi-monotonic）：数学函数在某段区间上非递减时，它的浮点近似也非递减；数学函数非递增时，近似也非递增。并非所有 1 ulp 精度的近似都自动满足单调性要求。各方法的具体误差上界（1 ulp、2 ulp、2.5 ulp 等）写在各自的成员页里。

### 整数运算与溢出

平台对 `int` 和 `long` 使用带符号的二进制补码整数运算。开发者应选择合适的原始类型，使算术运算始终产生正确结果，有时这意味着运算结果不能超出计算所需的取值范围；最佳实践是选择不会溢出的类型和算法。当结果大小属于 `int` 或 `long` 范围而需要检测溢出时，可以用 `addExact`、`subtractExact`、`multiplyExact`、`toIntExact` 等“精确”方法，它们在结果溢出时抛出 `ArithmeticException`。

其他算术运算（如除法、绝对值、自增、自减、取负）只在某一个特定的最小值或最大值处才会溢出：例如 `abs(Integer.MIN_VALUE)` 仍返回负数，`Integer.MIN_VALUE / -1` 回绕成 `Integer.MIN_VALUE`。这类情况应根据需要与最小值或最大值做检查，或改用 `negateExact`、`incrementExact`、`decrementExact` 这类溢出即抛异常的方法。

### 使用示例

**由直角坐标求极角**

<!-- doctest java/lang/Math/MathJob015.java#atan2-basic -->
```java
{
    System.out.println("atan2(1, 1) 约等于 PI/4 -> " + fmt(Math.atan2(1.0, 1.0)));
// => atan2(1, 1) 约等于 PI/4 -> 0.785398
    System.out.println("atan2(1, 0) 约等于 PI/2 -> " + fmt(Math.atan2(1.0, 0.0)));
// => atan2(1, 0) 约等于 PI/2 -> 1.570796
    System.out.println("atan2(1, -1) 约等于 3*PI/4 -> " + fmt(Math.atan2(1.0, -1.0)));
// => atan2(1, -1) 约等于 3*PI/4 -> 2.356194
    System.out.println("atan2(0, 1) -> " + Math.atan2(0.0, 1.0));
// => atan2(0, 1) -> 0.0
    System.out.println("atan2(1, 0) == PI / 2 -> "
            + (Math.atan2(1.0, 0.0) == Math.PI / 2));
// => atan2(1, 0) == PI / 2 -> true
}
```
<!-- /doctest -->

**向负无穷取整与向下取模**

<!-- doctest java/lang/Math/MathJob015.java#floorDiv-basic -->
```java
{
    System.out.println("floorDiv(4, 3) -> " + Math.floorDiv(4, 3) + "，4 / 3 -> " + (4 / 3));
// => floorDiv(4, 3) -> 1，4 / 3 -> 1
    System.out.println("floorDiv(-4, 3) -> " + Math.floorDiv(-4, 3) + "，-4 / 3 -> " + (-4 / 3));
// => floorDiv(-4, 3) -> -2，-4 / 3 -> -1
    System.out.println("floorDiv(4, -3) -> " + Math.floorDiv(4, -3) + "，4 / -3 -> " + (4 / -3));
// => floorDiv(4, -3) -> -2，4 / -3 -> -1
    System.out.println("floorDiv(-4, -3) -> " + Math.floorDiv(-4, -3));
// => floorDiv(-4, -3) -> 1
    System.out.println("floorDiv(6, 3) -> " + Math.floorDiv(6, 3));
// => floorDiv(6, 3) -> 2
    System.out.println("floorDiv(7L, 2L) -> " + Math.floorDiv(7L, 2L));
// => floorDiv(7L, 2L) -> 3
    System.out.println("floorDiv(-7L, 2L) -> " + Math.floorDiv(-7L, 2L));
// => floorDiv(-7L, 2L) -> -4
}
```
<!-- /doctest -->

<!-- doctest java/lang/Math/MathJob015.java#floorMod-basic -->
```java
{
    System.out.println("floorMod(4, 3) -> " + Math.floorMod(4, 3) + "，4 % 3 -> " + (4 % 3));
// => floorMod(4, 3) -> 1，4 % 3 -> 1
    System.out.println("floorMod(-4, 3) -> " + Math.floorMod(-4, 3) + "，-4 % 3 -> " + (-4 % 3));
// => floorMod(-4, 3) -> 2，-4 % 3 -> -1
    System.out.println("floorMod(4, -3) -> " + Math.floorMod(4, -3) + "，4 % -3 -> " + (4 % -3));
// => floorMod(4, -3) -> -2，4 % -3 -> 1
    System.out.println("floorMod(-4, -3) -> " + Math.floorMod(-4, -3) + "，-4 % -3 -> " + (-4 % -3));
// => floorMod(-4, -3) -> -1，-4 % -3 -> -1
    System.out.println("floorMod(5L, 3L) -> " + Math.floorMod(5L, 3L));
// => floorMod(5L, 3L) -> 2
    System.out.println("floorMod(-5L, 3L) -> " + Math.floorMod(-5L, 3L));
// => floorMod(-5L, 3L) -> 1
    System.out.println("floorDiv * y + floorMod == x -> "
            + (Math.floorDiv(-17, 5) * 5 + Math.floorMod(-17, 5) == -17));
// => floorDiv * y + floorMod == x -> true
}
```
<!-- /doctest -->

**整数溢出检查**

<!-- doctest java/lang/Math/MathJob015.java#addExact-overflow -->
```java
{
    try {
        Math.addExact(Integer.MAX_VALUE, 1);
        System.out.println("未抛异常");
// => int 溢出 -> java.lang.ArithmeticException: integer overflow
    } catch (ArithmeticException ex) {
        System.out.println("int 溢出 -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => long 溢出 -> java.lang.ArithmeticException: long overflow
    }
    try {
        Math.addExact(Long.MAX_VALUE, 1L);
        System.out.println("未抛异常");
// => 溢出边界往下一位 -> 2147483647
    } catch (ArithmeticException ex) {
        System.out.println("long 溢出 -> " + ex.getClass().getName() + ": " + ex.getMessage());
    }
    System.out.println("溢出边界往下一位 -> " + Math.addExact(Integer.MAX_VALUE - 1, 1));
}
```
<!-- /doctest -->

{{Members java.lang.Math}}

## 版本兼容性

下表汇总本类的静态常量、静态方法等全部成员的兼容情况：

{{Compat java.lang.Math}}

{{MemberCompat java.lang.Math}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [StrictMath](../StrictMath/index.md) —— 要求逐位可复现结果的严格版本
- [BigDecimal](../BigDecimal/index.md) —— 需要任意精度十进制计算时的选择
- [NumberFormat](../text/NumberFormat/index.md) —— 按区域格式化数字
