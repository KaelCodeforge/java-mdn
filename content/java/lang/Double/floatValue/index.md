---
title: floatValue()
compat: java.lang.Double#floatValue
---

# floatValue()

```java
public float floatValue()
```

## 描述

把该 `Double` 对象表示的 `double` 值经过**窄化基本类型转换**转成 `float`，效果等同于 `(float) value`。

`float` 只有 24 位有效精度（十进制约 7 位有效数字），而 `double` 有 53 位，因此转换通常要舍入：数值过大超出 `Float.MAX_VALUE` 时变成 `Float.POSITIVE_INFINITY`（例如 `1e300`），过小的非零值可能变成 `0.0`。`NaN`、两个无穷和带符号零会原样保留。需要精确表示时请继续使用 `doubleValue()`。

## 返回值

返回该对象所表示的 `double` 值转换成的 `float`（可能因精度不足而舍入或溢出为无穷）。

## 示例

<!-- doctest java/lang/Double/DoubleJob31.java#floatValue-basic -->
```java
System.out.println("new Double(1.5).floatValue() = " + new Double(1.5).floatValue());
// => new Double(1.5).floatValue() = 1.5
System.out.println("new Double(0.1).floatValue() = " + new Double(0.1).floatValue());
// => new Double(0.1).floatValue() = 0.1
System.out.println("new Double(-2.75).floatValue() = " + new Double(-2.75).floatValue());
// => new Double(-2.75).floatValue() = -2.75
System.out.println("new Double(1e300).floatValue() = " + new Double(1e300).floatValue());
// => new Double(1e300).floatValue() = Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#floatValue}}

## 参见

- {{Jref java.lang.Double#doubleValue}}：取回原始 `double`，不损失精度
- {{Jref java.lang.Double#intValue}}：转成 `int`
- {{Jref java.lang.Double#byteValue}}：转成 `byte`
- [`Double`](../index.md) —— 这个类型的全部成员
