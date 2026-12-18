---
title: longValue()
compat: java.lang.Double#longValue
---

# longValue()

```java
public long longValue()
```

## 描述

把 `Double` 对象包装的 `double` 值经**窄化基本类型转换**（narrowing primitive conversion）转成 `long` 返回，效果等同于对原始值写 `(long) value`。它继承自 `Number`，与 `intValue`、`shortValue`、`byteValue` 一起提供从浮点到整数的转换。

转换规则按基本类型窄化处理，而不是抛异常：

| 情况 | 结果 |
|---|---|
| 普通小数（如 `3.99`、`-3.99`） | 向零截断，小数部分直接丢弃，得到 `3`、`-3` |
| 超出 `long` 范围（过大或过小） | 饱和到 `Long.MAX_VALUE` 或 `Long.MIN_VALUE` |
| `NaN` | 返回 `0` |
| 正负无穷 | 分别为 `Long.MAX_VALUE` 和 `Long.MIN_VALUE` |

要四舍五入到整数，应先用 `Math.round`；要检测精度丢失或溢出，本方法不会给出任何提示。

## 返回值

返回 `long`：`double` 值向零截断后的整数；`NaN` 返回 `0`，超出范围时返回 `Long.MAX_VALUE` 或 `Long.MIN_VALUE`。

## 示例

<!-- doctest java/lang/Double/DoubleJob32.java#longValue-basic -->
```java
System.out.println("new Double(3.99).longValue() = " + new Double(3.99).longValue());
// => new Double(3.99).longValue() = 3
System.out.println("new Double(-3.99).longValue() = " + new Double(-3.99).longValue());
// => new Double(-3.99).longValue() = -3
System.out.println("new Double(0.5).longValue() = " + new Double(0.5).longValue());
// => new Double(0.5).longValue() = 0
System.out.println("new Double(Double.MAX_VALUE).longValue() = " + new Double(Double.MAX_VALUE).longValue());
// => new Double(Double.MAX_VALUE).longValue() = 9223372036854775807
System.out.println("new Double(1e19).longValue() = " + new Double(1e19).longValue());
// => new Double(1e19).longValue() = 9223372036854775807
System.out.println("new Double(Double.NaN).longValue() = " + new Double(Double.NaN).longValue());
// => new Double(Double.NaN).longValue() = 0
System.out.println("new Double(Infinity).longValue() = " + new Double(Double.POSITIVE_INFINITY).longValue());
// => new Double(Infinity).longValue() = 9223372036854775807
System.out.println("new Double(-Infinity).longValue() = " + new Double(Double.NEGATIVE_INFINITY).longValue());
// => new Double(-Infinity).longValue() = -9223372036854775808
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#longValue}}

## 参见

- {{Jref java.lang.Double#intValue}}：窄化到 `int`
- {{Jref java.lang.Double#shortValue}}：窄化到 `short`
- {{Jref java.lang.Double#doubleValue}}：取回原始 `double` 值
- {{Jref java.lang.Math#round}}：四舍五入到 `long`
- [`Double`](../index.md) —— 这个类型的全部成员
