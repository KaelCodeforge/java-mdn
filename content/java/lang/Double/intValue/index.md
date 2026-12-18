---
title: intValue()
compat: java.lang.Double#intValue
---

# intValue()

```java
public int intValue()
```

## 描述

把该 `Double` 对象表示的 `double` 值经过**窄化基本类型转换**转成 `int`，效果等同于 `(int) value`：向零舍入丢弃小数部分，并且做饱和截断而不是回绕。

转换规则（Java 语言规范中的窄化基本类型转换）：

- 正数向下取整、负数向上取整（都朝向零），例如 `3.99` 得 `3`，`-3.99` 得 `-3`。
- 值大于 `Integer.MAX_VALUE`（包括 `POSITIVE_INFINITY`）时得到 `Integer.MAX_VALUE`；值小于 `Integer.MIN_VALUE`（包括 `NEGATIVE_INFINITY`）时得到 `Integer.MIN_VALUE`。
- `NaN` 得到 `0`。

需要保留小数时用 `doubleValue()`；需要更大整数范围时用 `longValue()`。

## 返回值

返回该对象所表示的 `double` 值转换成的 `int`，小数部分被舍去；超出 `int` 范围时饱和为 `Integer.MAX_VALUE` 或 `Integer.MIN_VALUE`，`NaN` 转换为 `0`。

## 示例

<!-- doctest java/lang/Double/DoubleJob31.java#intValue-basic -->
```java
System.out.println("new Double(3.99).intValue() = " + new Double(3.99).intValue());
// => new Double(3.99).intValue() = 3
System.out.println("new Double(-3.99).intValue() = " + new Double(-3.99).intValue());
// => new Double(-3.99).intValue() = -3
System.out.println("new Double(42.0).intValue() = " + new Double(42.0).intValue());
// => new Double(42.0).intValue() = 42
System.out.println("new Double(1e20).intValue() = " + new Double(1e20).intValue());
// => new Double(1e20).intValue() = 2147483647
System.out.println("new Double(Double.NaN).intValue() = " + new Double(Double.NaN).intValue());
// => new Double(Double.NaN).intValue() = 0
System.out.println("new Double(Double.POSITIVE_INFINITY).intValue() = " + new Double(Double.POSITIVE_INFINITY).intValue());
// => new Double(Double.POSITIVE_INFINITY).intValue() = 2147483647
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#intValue}}

## 参见

- {{Jref java.lang.Double#byteValue}}：转成 `byte`
- {{Jref java.lang.Double#floatValue}}：转成 `float`
- {{Jref java.lang.Double#doubleValue}}：取回原始的 `double`
- [`Double`](../index.md) —— 这个类型的全部成员
