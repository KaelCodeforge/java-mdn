---
title: doubleValue()
compat: java.lang.Float#doubleValue
---

# doubleValue()

```java
public double doubleValue()
```

## 描述

把 `Float` 对象包装的 `float` 值经**拓宽基本类型转换**（widening primitive conversion）转成 `double` 返回，效果等同于 `(double) value`。它继承自 `Number`，转为双精度后可以交给只接受 `double` 的 API。

`float` 的精度（24 位有效二进制位）比 `double`（53 位）低，所以这个拓宽转换是**精确**的：`double` 能完整表示原来的 `float` 值，不会引入新的误差。只是因为十进制显示时 `double` 保留了更多位，看起来会「变长」，例如 `0.1f` 转成 `double` 得到的是 `0.10000000149011612`，而不是 `0.1`。`NaN` 和正负无穷原样保留，`-0.0f` 转成 `-0.0d`。

## 返回值

返回 `double`：与当前 `Float` 包装值数值相同的 `double` 值，转换精确、不丢精度。

## 示例

<!-- doctest java/lang/Float/FloatJob32.java#doubleValue-basic -->
```java
System.out.println("new Float(1.5f).doubleValue() = " + new Float(1.5f).doubleValue());
// => new Float(1.5f).doubleValue() = 1.5
System.out.println("new Float(0.1f).doubleValue() = " + new Float(0.1f).doubleValue());
// => new Float(0.1f).doubleValue() = 0.10000000149011612
System.out.println("与 (double) 0.1f 一致: " + (new Float(0.1f).doubleValue() == (double) 0.1f));
// => 与 (double) 0.1f 一致: true
System.out.println("new Float(Float.MAX_VALUE).doubleValue() = " + new Float(Float.MAX_VALUE).doubleValue());
// => new Float(Float.MAX_VALUE).doubleValue() = 3.4028234663852886E38
System.out.println("new Float(Float.NaN).doubleValue() isNaN = "
        + Double.isNaN(new Float(Float.NaN).doubleValue()));
// => new Float(Float.NaN).doubleValue() isNaN = true
System.out.println("new Float(Infinity).doubleValue() = "
        + new Float(Float.POSITIVE_INFINITY).doubleValue());
// => new Float(Infinity).doubleValue() = Infinity
double negativeZeroDouble = new Float(-0.0f).doubleValue();
System.out.println("new Float(-0.0f).doubleValue() -> 1.0 / 它 = " + (1.0 / negativeZeroDouble));
// => new Float(-0.0f).doubleValue() -> 1.0 / 它 = -Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Float#doubleValue}}

## 参见

- {{Jref java.lang.Float#floatValue}}：取回原始的 `float` 值
- {{Jref java.lang.Double#valueOf-double}}：把 `double` 装箱成 `Double`
- [`Float`](../index.md) —— 这个类型的全部成员
