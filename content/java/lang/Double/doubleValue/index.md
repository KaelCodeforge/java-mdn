---
title: doubleValue()
compat: java.lang.Double#doubleValue
---

# doubleValue()

```java
public double doubleValue()
```

## 描述

返回这个 `Double` 对象所表示的 `double` 值（原始类型）。它是 `Number.doubleValue()` 的实现，也是自动拆箱调用的方法：`Double` 直接持有原始 `double`，所以不做任何转换。

值按原样返回：`NaN`、`Infinity`、`-0.0` 都不会被改变。需要转成其他数值类型时，用继承自 `Number` 的 `byteValue()`、`shortValue()`、`intValue()`、`longValue()`、`floatValue()`；其中转 `float` 会损失精度。

## 返回值

返回这个对象所表示的 `double` 原始值，与构造或装箱时传入的值完全相同。

## 示例

<!-- doctest java/lang/Double/DoubleJob31.java#doubleValue-basic -->
```java
Double value = new Double(3.5);
double raw = value.doubleValue();
System.out.println("doubleValue() = " + raw);
// => doubleValue() = 3.5
System.out.println("doubleValue() == 3.5: " + (raw == 3.5));
// => doubleValue() == 3.5: true
System.out.println("new Double(-0.0).doubleValue() = " + new Double(-0.0).doubleValue());
// => new Double(-0.0).doubleValue() = -0.0
System.out.println("new Double(Double.NaN).doubleValue() 是 NaN: "
        + Double.isNaN(new Double(Double.NaN).doubleValue()));
// => new Double(Double.NaN).doubleValue() 是 NaN: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#doubleValue}}

## 参见

- {{Jref java.lang.Double#valueOf-double}}：把 `double` 装箱成 `Double`
- {{Jref java.lang.Double#floatValue}}：转成 `float`（可能损失精度）
- {{Jref java.lang.Double#intValue}}：转成 `int`
- [`Double`](../index.md) —— 这个类型的全部成员
