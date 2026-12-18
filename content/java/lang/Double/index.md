---
title: Double
compat: java.lang.Double
---

# Double

**`Double`** 把基本类型 `double` 的值包装成对象。每个 `Double` 对象内部只有一个 `double` 类型的字段；除此之外，这个类还提供了 `double` 与 `String` 互转的方法、若干常量，以及处理 `double` 时常用的其他方法。

## 描述

`Double` 是不可变的 `final` 类，继承 `Number` 并实现 `Comparable<Double>`。它把 IEEE 754 双精度 64 位浮点数包装为对象：一个对象只含一个 `double` 字段，构造完成之后值不再改变。拆箱（`doubleValue()`）与装箱（`valueOf(double)`）让 `double` 和 `Double` 在源码里可以按需要互相转换。

这个类提供的能力大致分五组：

| 分组 | 成员 | 说明 |
|---|---|---|
| 常量 | {{Jref java.lang.Double#MAX_VALUE}}、{{Jref java.lang.Double#MIN_VALUE}}、{{Jref java.lang.Double#MIN_NORMAL}} | 有限值的边界与最小规格化值 |
| | {{Jref java.lang.Double#POSITIVE_INFINITY}}、{{Jref java.lang.Double#NEGATIVE_INFINITY}}、{{Jref java.lang.Double#NaN}} | 无穷与非数 |
| | {{Jref java.lang.Double#SIZE}}、{{Jref java.lang.Double#BYTES}}、{{Jref java.lang.Double#MAX_EXPONENT}}、{{Jref java.lang.Double#MIN_EXPONENT}}、{{Jref java.lang.Double#TYPE}} | 位宽、字节数、指数范围与基本类型镜像 |
| 文本互转 | {{Jref java.lang.Double#parseDouble}}、{{Jref java.lang.Double#valueOf-String}}、{{Jref java.lang.Double#toString-double}}、{{Jref java.lang.Double#toHexString}} | 字符串解析为 `double`、格式化回字符串 |
| 比较与哈希 | {{Jref java.lang.Double#compare}}、{{Jref java.lang.Double#compareTo}}、{{Jref java.lang.Double#equals}}、{{Jref java.lang.Double#hashCode}} | 处理 `NaN` 与带符号零的严格顺序和相等 |
| 位表示与数值转换 | {{Jref java.lang.Double#doubleToLongBits}}、{{Jref java.lang.Double#doubleToRawLongBits}}、{{Jref java.lang.Double#longBitsToDouble}}、`byteValue` / `intValue` / `longValue` / `floatValue` / `doubleValue` | 在 IEEE 754 位模式和基本类型之间转换 |

### 特殊浮点值

`double` 有三个需要额外记住的值，`Double` 都为它们提供了常量：

- **无穷**：`POSITIVE_INFINITY` 与 `NEGATIVE_INFINITY`。正数运算超出 `MAX_VALUE` 能表示的范围时溢出为正无穷，例如 `Double.MAX_VALUE * 2`；`1.0 / 0.0` 与 `-1.0 / 0.0` 也分别得到正、负无穷。
- **`NaN`**（Not-a-Number）：`0.0 / 0.0`、`Math.sqrt(-1)` 这类没有实数结果的运算得到它。`NaN == NaN` 是 `false`，判断要用 `Double.isNaN(x)`。
- **带符号零**：`+0.0` 与 `-0.0` 用 `==` 比较是相等的，但位模式不同，所以 `Double.valueOf(0.0).equals(Double.valueOf(-0.0))` 是 `false`。

### 比较：运算符与 compare

原始 `double` 的 `<`、`==` 运算符处理不了 `NaN` 和带符号零的排序需求。`Double.compare(a, b)` 与 `compareTo` 规定 `NaN` 等于自身且大于其他所有值、`0.0` 大于 `-0.0`，由此得到的自然顺序与 `equals` 一致，可以直接用于排序和有序集合。

### 构造器与静态工厂

`new Double(double)` 与 `new Double(String)` 每次都会新建对象；日常装箱优先用 `Double.valueOf(double)` / `Double.valueOf(String)`，解析字符串还可以用 `Double.parseDouble(String)` 直接得到原始 `double`。

<!-- doctest java/lang/Double/DoubleJob31.java#class-overview -->
```java
Double price = new Double(19.9);
System.out.println("包装一个 double: " + price.doubleValue());
// => 包装一个 double: 19.9
System.out.println("解析文本: " + Double.parseDouble("3.14"));
// => 解析文本: 3.14
System.out.println("再转回文本: " + price.toString());
// => 再转回文本: 19.9
System.out.println("NaN 不等于自身: " + (Double.NaN == Double.NaN));
// => NaN 不等于自身: false
System.out.println("Infinity 来自溢出: " + Double.MAX_VALUE * 2);
// => Infinity 来自溢出: Infinity
System.out.println("比较大小: " + Double.compare(1.0, 2.0));
// => 比较大小: -1
```
<!-- /doctest -->

{{Members java.lang.Double}}

## 版本兼容性

下表逐行列出全部成员的兼容情况：

{{Compat java.lang.Double}}

{{MemberCompat java.lang.Double}}

## 参见

- [Integer](../Integer/index.md) —— `int` 的包装类
- [Long](../Long/index.md) —— `long` 的包装类
- [Number](../Number/index.md) —— `Double` 继承的数值类型基类
- [`java.lang`](../index.md) —— 本包全部类型
