---
title: isFinite()
compat: java.lang.Double#isFinite
---

# isFinite()

```java
public static boolean isFinite(double value)
```

## 描述

`Double.isFinite(double)` 是一个静态判定方法：参数是**有限**的浮点值时返回 `true`，`NaN` 和正负无穷都返回 `false`。需要把「正常数值」与「`NaN` / 无穷」分开处理时用它，比排除法（`!isNaN(d) && !isInfinite(d)`）更直接。

浮点运算不会因为溢出或除以零抛异常，而是产生 `Infinity`、`-Infinity` 或 `NaN`。校验计算结果是否可用时，`isFinite` 一次就能把这三类非有限值全部排除；`0.0`、`-0.0` 以及非规格化数都算有限值。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要检验的 <code>double</code> 值。</dd>
</dl>

## 返回值

返回 `boolean`：参数是有限的浮点值时返回 `true`；参数是 `NaN`（包含各种位模式的 `NaN`）或正负无穷时返回 `false`。

## 示例

<!-- doctest java/lang/Double/DoubleJob32.java#isFinite-basic -->
```java
System.out.println("Double.isFinite(0.0) = " + Double.isFinite(0.0));
// => Double.isFinite(0.0) = true
System.out.println("Double.isFinite(-0.0) = " + Double.isFinite(-0.0));
// => Double.isFinite(-0.0) = true
System.out.println("Double.isFinite(1.5) = " + Double.isFinite(1.5));
// => Double.isFinite(1.5) = true
System.out.println("Double.isFinite(-1.5) = " + Double.isFinite(-1.5));
// => Double.isFinite(-1.5) = true
System.out.println("Double.isFinite(MAX_VALUE) = " + Double.isFinite(Double.MAX_VALUE));
// => Double.isFinite(MAX_VALUE) = true
System.out.println("Double.isFinite(MIN_VALUE) = " + Double.isFinite(Double.MIN_VALUE));
// => Double.isFinite(MIN_VALUE) = true
System.out.println("Double.isFinite(NaN) = " + Double.isFinite(Double.NaN));
// => Double.isFinite(NaN) = false
System.out.println("Double.isFinite(Infinity) = " + Double.isFinite(Double.POSITIVE_INFINITY));
// => Double.isFinite(Infinity) = false
System.out.println("Double.isFinite(-Infinity) = " + Double.isFinite(Double.NEGATIVE_INFINITY));
// => Double.isFinite(-Infinity) = false
System.out.println("1.0 / 0.0 不是有限值: " + !Double.isFinite(1.0 / 0.0));
// => 1.0 / 0.0 不是有限值: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#isFinite}}

## 参见

- {{Jref java.lang.Double#isInfinite-double}}：只判断是否为正负无穷
- {{Jref java.lang.Double#isNaN-double}}：只判断是否为 `NaN`
- {{Jref java.lang.Double#MAX_VALUE}}：最大的有限正数
- [`Double`](../index.md) —— 这个类型的全部成员
