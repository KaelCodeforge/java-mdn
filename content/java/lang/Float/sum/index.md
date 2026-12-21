---
title: sum()
compat: java.lang.Float#sum
---

# sum()

```java
public static float sum(float value, float other)
```

## 描述

`Float` 的静态方法 **`sum(float, float)`** 按 `+` 运算符的规则把两个 `float` 值相加并返回结果。它常作为方法引用传给 `reduce` 等归约操作，与 `Float.max`、`Float.min` 一起构成数值流归约的常用函数。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>第一个操作数。</dd>
<dt><code>other</code></dt>
<dd>第二个操作数。</dd>
</dl>

## 返回值

返回 `value + other` 的结果。因为就是浮点加法，所以遵循 IEEE 754 的规则：超出 `float` 范围时溢出成对应符号的无穷大；任一操作数为 `NaN` 时结果为 `NaN`；正无穷加负无穷得到 `NaN`。

## 示例

**基本相加**

<!-- doctest java/lang/Float/FloatJob033.java#sum-basic -->
```java
System.out.println("Float.sum(1.5f, 2.25f) = " + Float.sum(1.5f, 2.25f));
// => Float.sum(1.5f, 2.25f) = 3.75
System.out.println("Float.sum(-1.5f, 1.5f) = " + Float.sum(-1.5f, 1.5f));
// => Float.sum(-1.5f, 1.5f) = 0.0
System.out.println("Float.sum(0.1f, 0.2f) = " + Float.sum(0.1f, 0.2f));
// => Float.sum(0.1f, 0.2f) = 0.3
System.out.println("与 + 运算符结果一致: " + (Float.sum(0.1f, 0.2f) == (0.1f + 0.2f)));
// => 与 + 运算符结果一致: true
System.out.println("Float.sum(Float.MAX_VALUE, Float.MAX_VALUE) = "
        + Float.sum(Float.MAX_VALUE, Float.MAX_VALUE));
// => Float.sum(Float.MAX_VALUE, Float.MAX_VALUE) = Infinity
```
<!-- /doctest -->

`Float.sum` 与直接写 `+` 的结果逐位一致；`Float.MAX_VALUE + Float.MAX_VALUE` 溢出成 `Infinity`。

**特殊值**

<!-- doctest java/lang/Float/FloatJob033.java#sum-special -->
```java
System.out.println("Float.sum(Float.NaN, 1.0f) = " + Float.sum(Float.NaN, 1.0f));
// => Float.sum(Float.NaN, 1.0f) = NaN
System.out.println("Float.sum(Float.POSITIVE_INFINITY, 1.0f) = "
        + Float.sum(Float.POSITIVE_INFINITY, 1.0f));
// => Float.sum(Float.POSITIVE_INFINITY, 1.0f) = Infinity
System.out.println("Float.sum(POSITIVE_INFINITY, NEGATIVE_INFINITY) = "
        + Float.sum(Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY));
// => Float.sum(POSITIVE_INFINITY, NEGATIVE_INFINITY) = NaN
```
<!-- /doctest -->

`NaN` 会传播；正无穷加有限值仍是正无穷；正无穷与负无穷相加得到 `NaN`。

## 版本兼容性

{{Compat java.lang.Float#sum}}

## 参见

- {{Jref java.lang.Float#max}}：取较大值
- {{Jref java.lang.Float#min}}：取较小值
- {{Jref java.lang.Double#sum}}：`double` 版本
- [`Float`](../index.md)：这个类型的全部成员
