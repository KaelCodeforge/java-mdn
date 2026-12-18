---
title: BigDecimalLayoutForm
compat: java.util.Formatter#BigDecimalLayoutForm
---

# BigDecimalLayoutForm

`Formatter.BigDecimalLayoutForm` 是 `Formatter` 里声明的嵌套枚举，用来指定 `BigDecimal` 数值的**布局形式**：是按计算机化的科学计数法排布，还是按普通十进制小数排布。

## 语法

```java
public static final enum BigDecimalLayoutForm
```

## 描述

它有两个枚举常量：

| 常量 | 含义 |
|---|---|
| `SCIENTIFIC` | 按计算机化的科学计数法排布 `BigDecimal`：一位整数数字、小数点、小数部分，再接 `E` 与指数 |
| `DECIMAL_FLOAT` | 把 `BigDecimal` 按普通十进制小数排布：整数部分、小数点、小数部分 |

`Formatter` 在格式化 `BigDecimal` 参数时按转换符选用其中一种：

- 科学计数法转换符 `e`、`E` 使用 `SCIENTIFIC`；
- 十进制小数转换符 `f` 使用 `DECIMAL_FLOAT`；
- 通用转换符 `g`、`G` 在舍入后的数值处于 `10^-4` 到 `10^精度` 之间时使用 `DECIMAL_FLOAT`，否则使用 `SCIENTIFIC`。

这个枚举是公开的嵌套类型，但 `Formatter` 的公开方法并不接收它作为参数，它主要在格式化实现内部被选择；使用 `Formatter` 的代码通常只需理解这两个常量的含义，并知道 `%e` 与 `%f` 分别对应哪种布局。

## 示例

**枚举常量以及两种布局对应的格式化结果**

<!-- doctest java/util/Formatter/FormatterJob074.java#BigDecimalLayoutForm-basic -->
```java
System.out.println("values() -> " + java.util.Arrays.toString(
        Formatter.BigDecimalLayoutForm.values()));
// => values() -> [SCIENTIFIC, DECIMAL_FLOAT]
System.out.println("valueOf(\"SCIENTIFIC\") -> "
        + Formatter.BigDecimalLayoutForm.valueOf("SCIENTIFIC"));
// => valueOf("SCIENTIFIC") -> SCIENTIFIC
System.out.println("ordinal -> SCIENTIFIC="
        + Formatter.BigDecimalLayoutForm.SCIENTIFIC.ordinal()
        + ", DECIMAL_FLOAT=" + Formatter.BigDecimalLayoutForm.DECIMAL_FLOAT.ordinal());
// => ordinal -> SCIENTIFIC=0, DECIMAL_FLOAT=1
StringBuilder decimalSb = new StringBuilder();
Formatter decimalFmt = new Formatter(decimalSb, Locale.US);
java.math.BigDecimal value = new java.math.BigDecimal("1234.5");
decimalFmt.format("%e | %f", value, value);
System.out.println("科学计数法 | 小数形式 -> [" + decimalSb + "]");
// => 科学计数法 | 小数形式 -> [1.234500e+03 | 1234.500000]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Formatter#BigDecimalLayoutForm}}

## 参见

- {{Jref java.util.Formatter#format}}：使用格式说明符格式化 `BigDecimal` 等参数
- {{Jref java.util.Formatter#Formatter}}：`BigDecimalLayoutForm` 所属的外部类构造器
- [`Formatter`](../index.md)：这个类型的全部成员
