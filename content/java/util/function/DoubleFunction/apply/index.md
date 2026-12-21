---
title: apply()
compat: java.util.function.DoubleFunction#apply
---

# apply()

```java
public abstract R apply(double value)
```

## 描述

对给定的 `double` 参数应用这个函数，返回一个类型为 `R` 的结果。

`apply` 是 `DoubleFunction` 唯一的抽象方法（函数式方法），写 lambda 如 `value -> "value=" + value` 就是在实现这个方法。它的形状和 `Function<Double, R>` 的 `apply` 一样，只是入参是原始类型 `double`，不需要装箱。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>传给这次调用的 <code>double</code> 参数。可以是任意 <code>double</code>，包括 <code>NaN</code>、正负无穷和 <code>-0.0</code>，由实现按普通 <code>double</code> 规则处理。</dd>
</dl>

## 返回值

返回函数计算出的 `R` 类型结果，具体值完全由实现决定；可以是有限数对应的对象，也可以是 `null`，接口不做非空约定。实现里抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/DoubleFunction/DoubleFunctionBasics.java#apply-basic -->
```java
DoubleFunction<String> currency = value -> String.format("%.2f", value);
System.out.println("currency.apply(12.345): " + currency.apply(12.345));
// => currency.apply(12.345): 12.35
DoubleFunction<Integer> length = value -> ("x" + value).length();
System.out.println("length.apply(3.5): " + length.apply(3.5));
// => length.apply(3.5): 4
```
<!-- /doctest -->

**返回 null**

<!-- doctest java/util/function/DoubleFunction/DoubleFunctionBasics.java#apply-null -->
```java
DoubleFunction<String> nullable = value -> value < 0.0 ? null : "ok";
System.out.println("nullable.apply(1.0): " + nullable.apply(1.0));
// => nullable.apply(1.0): ok
System.out.println("nullable.apply(-1.0): " + nullable.apply(-1.0));
// => nullable.apply(-1.0): null
```
<!-- /doctest -->

**特殊浮点值**

<!-- doctest java/util/function/DoubleFunction/DoubleFunctionBasics.java#apply-special -->
```java
DoubleFunction<String> describe = value -> Double.isNaN(value) ? "NaN"
        : value == Double.POSITIVE_INFINITY ? "+Infinity"
        : value == Double.NEGATIVE_INFINITY ? "-Infinity"
        : "finite";
System.out.println("describe(NaN): " + describe.apply(Double.NaN));
// => describe(NaN): NaN
System.out.println("describe(+Infinity): " + describe.apply(Double.POSITIVE_INFINITY));
// => describe(+Infinity): +Infinity
System.out.println("describe(-Infinity): " + describe.apply(Double.NEGATIVE_INFINITY));
// => describe(-Infinity): -Infinity
System.out.println("describe(0.0): " + describe.apply(0.0));
// => describe(0.0): finite
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.DoubleFunction#apply}}

## 参见

- [`DoubleFunction`](../index.md) —— 这个接口的全部成员
- [`Function`](../../Function/index.md) —— 泛型版本 `Function<T, R>` 的 `apply`
- [`DoubleUnaryOperator`](../../DoubleUnaryOperator/index.md) —— `double` 到 `double` 的一元运算接口
