---
title: isInfinite()
compat: java.lang.Double#isInfinite
---

# isInfinite()

```java
public boolean isInfinite()
public static boolean isInfinite(double value)
```

## 描述

判断一个 `double` 值是否为**无穷大**（正无穷 `POSITIVE_INFINITY` 或负无穷 `NEGATIVE_INFINITY`）。它有两个重载：无参实例方法判断当前 `Double` 对象包装的值，静态方法判断传入的原始 `double`。

浮点运算溢出（如 `Double.MAX_VALUE * 2`）或非零数除以零都不会抛异常，而是得到无穷大；`isInfinite` 用来识别这种结果。`NaN` 不算无穷大，对 `NaN` 返回 `false`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>静态重载要检验的 <code>double</code> 值；无参实例重载没有参数，检验的是对象自身包装的值。</dd>
</dl>

## 返回值

返回 `boolean`：值为正无穷或负无穷时返回 `true`，其余情况（有限的数、`NaN`）返回 `false`。

## 示例

<!-- doctest java/lang/Double/DoubleJob32.java#isInfinite-basic -->
```java
System.out.println("new Double(Infinity).isInfinite() = " + new Double(Double.POSITIVE_INFINITY).isInfinite());
// => new Double(Infinity).isInfinite() = true
System.out.println("new Double(-Infinity).isInfinite() = " + new Double(Double.NEGATIVE_INFINITY).isInfinite());
// => new Double(-Infinity).isInfinite() = true
System.out.println("new Double(1.0).isInfinite() = " + new Double(1.0).isInfinite());
// => new Double(1.0).isInfinite() = false
System.out.println("new Double(NaN).isInfinite() = " + new Double(Double.NaN).isInfinite());
// => new Double(NaN).isInfinite() = false
System.out.println("Double.isInfinite(Infinity) = " + Double.isInfinite(Double.POSITIVE_INFINITY));
// => Double.isInfinite(Infinity) = true
System.out.println("Double.isInfinite(-Infinity) = " + Double.isInfinite(Double.NEGATIVE_INFINITY));
// => Double.isInfinite(-Infinity) = true
System.out.println("Double.isInfinite(NaN) = " + Double.isInfinite(Double.NaN));
// => Double.isInfinite(NaN) = false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#isInfinite, java.lang.Double#isInfinite-double}}

## 参见

- {{Jref java.lang.Double#isFinite}}：判断是否为有限值（排除无穷和 `NaN`）
- {{Jref java.lang.Double#isNaN-double}}：判断是否为 `NaN`
- {{Jref java.lang.Double#POSITIVE_INFINITY}}：正无穷常量
- {{Jref java.lang.Double#NEGATIVE_INFINITY}}：负无穷常量
- [`Double`](../index.md) —— 这个类型的全部成员
