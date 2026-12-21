---
title: compare()
compat: java.lang.Float#compare
---

# compare()

```java
public static int compare(float value, float other)
```

## 描述

静态方法，比较两个 `float` 值的大小。返回整数的**符号**与 `Float.valueOf(value).compareTo(Float.valueOf(other))` 相同。

它与直接用 `<`、`>`、`==` 比较原始 `float` 有两点不同，恰好覆盖运算符无法处理的情况：

- `NaN` 被视为**等于自身**，并且**大于其他所有 `float` 值**（包括 `Float.POSITIVE_INFINITY`）。所以 `compare(NaN, NaN)` 是 `0`，`compare(NaN, 1.0f)` 是正数。
- `0.0f` 被视为**大于** `-0.0f`，所以 `compare(0.0f, -0.0f)` 是正数，而 `0.0f == -0.0f` 是 `true`。

这些规则让 `Float` 的自然顺序与 `equals` 保持一致，因此排序、`TreeSet`、`TreeMap` 或 `Comparator.comparingDouble` 用 `Float.compare` 时不会出现「`equals` 为 true 但比较结果不为 0」的矛盾。实现上先按数值比较，无法区分（相等、带符号零或 `NaN`）时再比较 `floatToIntBits` 的位模式。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要比较的第一个 <code>float</code> 值。</dd>
<dt><code>other</code></dt>
<dd>要比较的第二个 <code>float</code> 值。</dd>
</dl>

## 返回值

返回 `int`：`value` 与 `other` 数值相等时为 `0`；`value` 小于 `other` 时为负数（实现返回 `-1`）；`value` 大于 `other` 时为正数（实现返回 `1`）。`NaN` 视为等于自身且大于一切非 `NaN` 值，`0.0f` 大于 `-0.0f`。

## 示例

<!-- doctest java/lang/Float/FloatJob32.java#compare-basic -->
```java
System.out.println("Float.compare(1.0f, 2.0f) = " + Float.compare(1.0f, 2.0f));
// => Float.compare(1.0f, 2.0f) = -1
System.out.println("Float.compare(2.0f, 1.0f) = " + Float.compare(2.0f, 1.0f));
// => Float.compare(2.0f, 1.0f) = 1
System.out.println("Float.compare(1.5f, 1.5f) = " + Float.compare(1.5f, 1.5f));
// => Float.compare(1.5f, 1.5f) = 0
System.out.println("Float.compare(NaN, Infinity) = " + Float.compare(Float.NaN, Float.POSITIVE_INFINITY));
// => Float.compare(NaN, Infinity) = 1
System.out.println("Float.compare(Infinity, NaN) = " + Float.compare(Float.POSITIVE_INFINITY, Float.NaN));
// => Float.compare(Infinity, NaN) = -1
System.out.println("Float.compare(NaN, NaN) = " + Float.compare(Float.NaN, Float.NaN));
// => Float.compare(NaN, NaN) = 0
System.out.println("Float.compare(0.0f, -0.0f) = " + Float.compare(0.0f, -0.0f));
// => Float.compare(0.0f, -0.0f) = 1
System.out.println("Float.compare(-0.0f, 0.0f) = " + Float.compare(-0.0f, 0.0f));
// => Float.compare(-0.0f, 0.0f) = -1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Float#compare}}

## 参见

- {{Jref java.lang.Float#compareTo}}：实例方法版本，比较两个 `Float` 对象
- {{Jref java.lang.Float#equals}}：判断两个对象是否相等
- {{Jref java.lang.Double#compare}}：`double` 版本的比较方法
- [`Float`](../index.md) —— 这个类型的全部成员
