---
title: compare()
compat: java.lang.Double#compare
---

# compare()

```java
public static int compare(double value, double other)
```

## 描述

静态方法，比较两个 `double` 值的大小。返回整数的**符号**与 `Double.valueOf(value).compareTo(Double.valueOf(other))` 相同。

它和直接用 `<`、`>`、`==` 比较原始 `double` 有两点不同，恰好弥补了运算符无法处理的情况：

- `NaN` 被视为**等于自身**，并且**大于其他所有 `double` 值**（包括 `POSITIVE_INFINITY`）。所以 `compare(NaN, NaN)` 是 `0`，`compare(NaN, 1.0)` 是正数。
- `0.0` 被视为**大于** `-0.0`，所以 `compare(0.0, -0.0)` 是正数，而 `0.0 == -0.0` 是 `true`。

这些规则让 `Double` 的自然顺序与 `equals` 保持一致，因此排序、`TreeSet`、`TreeMap` 或 `Comparator.comparingDouble` 用 `Double.compare` 时不会出现「`equals` 为 true 但比较结果不为 0」的矛盾。实现上对非 `NaN` 的情况先比大小，无法区分（相等、带符号零或 `NaN`）时再比较 `doubleToLongBits` 的位模式。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要比较的第一个 <code>double</code> 值。</dd>
<dt><code>other</code></dt>
<dd>要比较的第二个 <code>double</code> 值。</dd>
</dl>

## 返回值

返回 `int`：`value` 与 `other` 数值相等时为 `0`；`value` 小于 `other` 时为负数（实现返回 `-1`）；`value` 大于 `other` 时为正数（实现返回 `1`）。`NaN` 视为等于自身且大于一切非 `NaN` 值，`0.0` 大于 `-0.0`。

## 示例

<!-- doctest java/lang/Double/DoubleJob31.java#compare-basic -->
```java
System.out.println("Double.compare(1.0, 2.0) = " + Double.compare(1.0, 2.0));
// => Double.compare(1.0, 2.0) = -1
System.out.println("Double.compare(2.0, 1.0) = " + Double.compare(2.0, 1.0));
// => Double.compare(2.0, 1.0) = 1
System.out.println("Double.compare(1.0, 1.0) = " + Double.compare(1.0, 1.0));
// => Double.compare(1.0, 1.0) = 0
System.out.println("Double.compare(0.0, -0.0) = " + Double.compare(0.0, -0.0));
// => Double.compare(0.0, -0.0) = 1
System.out.println("Double.compare(-0.0, 0.0) = " + Double.compare(-0.0, 0.0));
// => Double.compare(-0.0, 0.0) = -1
```
<!-- /doctest -->

`NaN` 与带符号零的特殊规则：

<!-- doctest java/lang/Double/DoubleJob31.java#compare-nan -->
```java
System.out.println("Double.compare(NaN, NaN) = " + Double.compare(Double.NaN, Double.NaN));
// => Double.compare(NaN, NaN) = 0
System.out.println("Double.compare(NaN, POSITIVE_INFINITY) = " + Double.compare(Double.NaN, Double.POSITIVE_INFINITY));
// => Double.compare(NaN, POSITIVE_INFINITY) = 1
System.out.println("Double.compare(POSITIVE_INFINITY, NaN) = " + Double.compare(Double.POSITIVE_INFINITY, Double.NaN));
// => Double.compare(POSITIVE_INFINITY, NaN) = -1
System.out.println("NaN > 任何非 NaN: " + (Double.compare(Double.NaN, Double.MAX_VALUE) > 0));
// => NaN > 任何非 NaN: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#compare}}

## 参见

- {{Jref java.lang.Double#compareTo}}：实例方法版本，比较两个 `Double` 对象
- {{Jref java.lang.Double#equals}}：判断两个对象是否相等
- {{Jref java.lang.Double#max}} / {{Jref java.lang.Double#min}}：取较大值 / 较小值
- [`Double`](../index.md) —— 这个类型的全部成员
