---
title: isNaN()
compat: java.lang.Double#isNaN
---

# isNaN()

```java
public boolean isNaN()
public static boolean isNaN(double value)
```

## 描述

判断一个 `double` 值是否为 **NaN**（Not-a-Number，非数）。有两个重载：无参实例方法判断 `Double` 对象包装的值，静态方法判断传入的原始 `double`。

NaN 是无效运算的结果，例如 `0.0 / 0.0`、`Infinity - Infinity` 或 `Math.sqrt(-1)`。它最特殊的性质是**不等于自身**：`Double.NaN == Double.NaN` 为 `false`，所以判断 NaN 必须用 `isNaN` 或等价的 `value != value`，不能用 `==`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>静态重载要检验的 <code>double</code> 值；无参实例重载没有参数，检验的是对象自身包装的值。</dd>
</dl>

## 返回值

返回 `boolean`：值为 `NaN` 时返回 `true`，否则（包括正负无穷和有限的数）返回 `false`。

## 示例

<!-- doctest java/lang/Double/DoubleJob32.java#isNaN-basic -->
```java
System.out.println("new Double(NaN).isNaN() = " + new Double(Double.NaN).isNaN());
// => new Double(NaN).isNaN() = true
System.out.println("new Double(1.0).isNaN() = " + new Double(1.0).isNaN());
// => new Double(1.0).isNaN() = false
System.out.println("Double.isNaN(NaN) = " + Double.isNaN(Double.NaN));
// => Double.isNaN(NaN) = true
System.out.println("Double.isNaN(0.0 / 0.0) = " + Double.isNaN(0.0 / 0.0));
// => Double.isNaN(0.0 / 0.0) = true
System.out.println("Double.isNaN(Infinity - Infinity) = " + Double.isNaN(Double.POSITIVE_INFINITY - Double.POSITIVE_INFINITY));
// => Double.isNaN(Infinity - Infinity) = true
System.out.println("Double.isNaN(0.0) = " + Double.isNaN(0.0));
// => Double.isNaN(0.0) = false
System.out.println("NaN != NaN: " + (Double.NaN != Double.NaN));
// => NaN != NaN: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#isNaN, java.lang.Double#isNaN-double}}

## 参见

- {{Jref java.lang.Double#NaN}}：`NaN` 常量
- {{Jref java.lang.Double#isFinite}}：判断是否为有限值
- {{Jref java.lang.Double#isInfinite-double}}：判断是否为无穷大
- {{Jref java.lang.Double#compare}}：把 `NaN` 视为等于自身且大于一切
- [`Double`](../index.md) —— 这个类型的全部成员
