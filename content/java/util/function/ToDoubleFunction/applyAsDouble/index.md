---
title: applyAsDouble()
compat: java.util.function.ToDoubleFunction#applyAsDouble
---

# applyAsDouble()

```java
public abstract double applyAsDouble(T value)
```

## 描述

对给定的参数应用这个函数，返回 `double` 结果。

`applyAsDouble` 是 `ToDoubleFunction` 唯一的抽象方法（函数式方法），写 lambda 如 `value -> value / 2.0` 就是在实现这个方法。

接口不限制输入的取值范围，也不约定是否接受 `null`；实现里抛出的异常会原样传给调用方。lambda 里从 `int` 计算 `double` 时注意运算类型：`value / 2` 先做整数除法再拓宽成 `double`，要保留小数部分就写 `value / 2.0`；除以零时浮点运算得到 `Infinity` 或 `NaN`，整数除法则抛出 `ArithmeticException`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>传给这次调用的函数参数，类型为 <code>T</code>。</dd>
</dl>

## 返回值

返回函数计算出的 `double` 结果，可以是有限数、`NaN`、正负无穷或 `-0.0`，具体由实现决定。

## 示例

<!-- doctest java/util/function/ToDoubleFunction/ToDoubleFunctionBasics.java#apply-as-double-basic -->
```java
ToDoubleFunction<Integer> celsiusToF = c -> c * 9.0 / 5 + 32;
System.out.println("0C -> " + celsiusToF.applyAsDouble(0));
// => 0C -> 32.0
System.out.println("100C -> " + celsiusToF.applyAsDouble(100));
// => 100C -> 212.0
System.out.println("-40C -> " + celsiusToF.applyAsDouble(-40));
// => -40C -> -40.0
ToDoubleFunction<Double> square = Math::sqrt;
System.out.println("sqrt.applyAsDouble(16.0): " + square.applyAsDouble(16.0));
// => sqrt.applyAsDouble(16.0): 4.0
```
<!-- /doctest -->

**整数除法与浮点除法**

<!-- doctest java/util/function/ToDoubleFunction/ToDoubleFunctionBasics.java#apply-as-double-truncation -->
```java
ToDoubleFunction<Integer> truncHalf = value -> value / 2;
System.out.println("truncHalf.applyAsDouble(5): " + truncHalf.applyAsDouble(5));
// => truncHalf.applyAsDouble(5): 2.0
System.out.println("half.applyAsDouble(5): " + half.applyAsDouble(5));
// => half.applyAsDouble(5): 2.5
System.out.println("half.applyAsDouble(-5): " + half.applyAsDouble(-5));
// => half.applyAsDouble(-5): -2.5
ToDoubleFunction<Integer> asDouble = value -> value;
System.out.println("asDouble.applyAsDouble(Integer.MAX_VALUE): " + asDouble.applyAsDouble(Integer.MAX_VALUE));
// => asDouble.applyAsDouble(Integer.MAX_VALUE): 2.147483647E9
```
<!-- /doctest -->

**特殊浮点值**

<!-- doctest java/util/function/ToDoubleFunction/ToDoubleFunctionBasics.java#apply-as-double-special -->
```java
ToDoubleFunction<Integer> reciprocal = value -> 1.0 / value;
System.out.println("reciprocal.applyAsDouble(0): " + reciprocal.applyAsDouble(0));
// => reciprocal.applyAsDouble(0): Infinity
System.out.println("reciprocal.applyAsDouble(-4): " + reciprocal.applyAsDouble(-4));
// => reciprocal.applyAsDouble(-4): -0.25
ToDoubleFunction<Double> log = Math::log;
System.out.println("log.applyAsDouble(-1.0): " + log.applyAsDouble(-1.0));
// => log.applyAsDouble(-1.0): NaN
System.out.println("log.applyAsDouble(0.0): " + log.applyAsDouble(0.0));
// => log.applyAsDouble(0.0): -Infinity
System.out.println("log.applyAsDouble(1.0): " + log.applyAsDouble(1.0));
// => log.applyAsDouble(1.0): 0.0
```
<!-- /doctest -->

**null 参数**

<!-- doctest java/util/function/ToDoubleFunction/ToDoubleFunctionBasics.java#apply-as-double-null -->
```java
ToDoubleFunction<String> parse = Double::parseDouble;
System.out.println("parse.applyAsDouble(\"2.5\"): " + parse.applyAsDouble("2.5"));
// => parse.applyAsDouble("2.5"): 2.5
try {
    parse.applyAsDouble(null);
} catch (NullPointerException e) {
    System.out.println("捕获: " + e.getClass().getSimpleName());
// => 捕获: NullPointerException
}
```
<!-- /doctest -->

**实现抛出异常**

<!-- doctest java/util/function/ToDoubleFunction/ToDoubleFunctionBasics.java#apply-as-double-exception -->
```java
ToDoubleFunction<String> maybeParse = text -> {
    if (text.isEmpty()) {
        throw new IllegalArgumentException("空字符串无法解析");
    }
    return Double.parseDouble(text);
};
System.out.println("maybeParse.applyAsDouble(\"3.5\"): " + maybeParse.applyAsDouble("3.5"));
// => maybeParse.applyAsDouble("3.5"): 3.5
try {
    maybeParse.applyAsDouble("");
} catch (IllegalArgumentException e) {
    System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 捕获: IllegalArgumentException: 空字符串无法解析
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.ToDoubleFunction#applyAsDouble}}

## 参见

- [`ToDoubleFunction`](../index.md) —— 这个接口的全部成员
- [`ToDoubleBiFunction`](../../ToDoubleBiFunction/index.md) —— 接收两个参数的 `double` 产出函数
- [`Function`](../../Function/index.md) —— 泛型结果的单参数函数
