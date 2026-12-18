---
title: applyAsDouble()
compat: java.util.function.ToDoubleBiFunction#applyAsDouble
---

# applyAsDouble()

```java
public abstract double applyAsDouble(T value, U other)
```

## 描述

对给定的两个参数应用这个函数，返回 `double` 结果。

`applyAsDouble` 是 `ToDoubleBiFunction` 唯一的抽象方法（函数式方法），写 lambda 如 `(left, right) -> (left + right) / 2.0` 就是在实现这个方法。

参数如何组合、是否可能返回 `NaN` 或无穷、是否接受 `null`，都由实现约定；实现里抛出的异常会原样传给调用方。lambda 里做除法时注意区分整数除法与浮点除法：`left / right` 先按 `int` 截断再拓宽成 `double`，写成 `(double) left / right` 才是浮点除法；浮点除以零得到 `Infinity` 或 `NaN`，而整数除以零抛出 `ArithmeticException`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>传给这次调用的第一个参数，类型为 <code>T</code>。</dd>
<dt><code>other</code></dt>
<dd>传给这次调用的第二个参数，类型为 <code>U</code>。</dd>
</dl>

## 返回值

返回函数计算出的 `double` 结果，可以是有限数、`NaN`、正负无穷或 `-0.0`，具体由实现决定。

## 示例

<!-- doctest java/util/function/ToDoubleBiFunction/ToDoubleBiFunctionBasics.java#apply-as-double-basic -->
```java
ToDoubleBiFunction<Integer, Integer> power = (base, exponent) -> Math.pow(base, exponent);
System.out.println("power.applyAsDouble(2, 10): " + power.applyAsDouble(2, 10));
// => power.applyAsDouble(2, 10): 1024.0
ToDoubleBiFunction<Double, Double> weighted = (price, rate) -> price * (1 + rate);
System.out.println("weighted.applyAsDouble(100.0, 0.15): " + weighted.applyAsDouble(100.0, 0.15));
// => weighted.applyAsDouble(100.0, 0.15): 114.99999999999999
ToDoubleBiFunction<String, Integer> chars = (text, times) -> (double) text.length() * times;
System.out.println("chars.applyAsDouble(\"abc\", 3): " + chars.applyAsDouble("abc", 3));
// => chars.applyAsDouble("abc", 3): 9.0
```
<!-- /doctest -->

**整数除法与浮点除法**

<!-- doctest java/util/function/ToDoubleBiFunction/ToDoubleBiFunctionBasics.java#apply-as-double-truncation -->
```java
ToDoubleBiFunction<Integer, Integer> intDivide = (left, right) -> left / right;
System.out.println("intDivide.applyAsDouble(7, 2): " + intDivide.applyAsDouble(7, 2));
// => intDivide.applyAsDouble(7, 2): 3.0
ToDoubleBiFunction<Integer, Integer> doubleDivide = (left, right) -> (double) left / right;
System.out.println("doubleDivide.applyAsDouble(7, 2): " + doubleDivide.applyAsDouble(7, 2));
// => doubleDivide.applyAsDouble(7, 2): 3.5
System.out.println("doubleDivide.applyAsDouble(-7, 2): " + doubleDivide.applyAsDouble(-7, 2));
// => doubleDivide.applyAsDouble(-7, 2): -3.5
System.out.println("doubleDivide.applyAsDouble(0, 0): " + doubleDivide.applyAsDouble(0, 0));
// => doubleDivide.applyAsDouble(0, 0): NaN
System.out.println("doubleDivide.applyAsDouble(1, 0): " + doubleDivide.applyAsDouble(1, 0));
// => doubleDivide.applyAsDouble(1, 0): Infinity
System.out.println("doubleDivide.applyAsDouble(-1, 0): " + doubleDivide.applyAsDouble(-1, 0));
// => doubleDivide.applyAsDouble(-1, 0): -Infinity
```
<!-- /doctest -->

**null 参数**

<!-- doctest java/util/function/ToDoubleBiFunction/ToDoubleBiFunctionBasics.java#apply-as-double-null -->
```java
ToDoubleBiFunction<String, Integer> parseDouble = (text, radix) -> radix == 10
        ? Double.parseDouble(text)
        : (double) Integer.parseInt(text, radix);
System.out.println("parseDouble.applyAsDouble(\"1.5\", 10): " + parseDouble.applyAsDouble("1.5", 10));
// => parseDouble.applyAsDouble("1.5", 10): 1.5
System.out.println("parseDouble.applyAsDouble(\"ff\", 16): " + parseDouble.applyAsDouble("ff", 16));
// => parseDouble.applyAsDouble("ff", 16): 255.0
try {
    parseDouble.applyAsDouble(null, 10);
} catch (NullPointerException e) {
    System.out.println("捕获: " + e.getClass().getSimpleName());
// => 捕获: NullPointerException
}
```
<!-- /doctest -->

**实现抛出异常**

<!-- doctest java/util/function/ToDoubleBiFunction/ToDoubleBiFunctionBasics.java#apply-as-double-exception -->
```java
ToDoubleBiFunction<String, String> ratio = (left, right) -> {
    int a = Integer.parseInt(left);
    int b = Integer.parseInt(right);
    if (b == 0) {
        throw new ArithmeticException("除数不能为零");
    }
    return (double) a / b;
};
System.out.println("ratio.applyAsDouble(\"6\", \"4\"): " + ratio.applyAsDouble("6", "4"));
// => ratio.applyAsDouble("6", "4"): 1.5
try {
    ratio.applyAsDouble("1", "0");
} catch (ArithmeticException e) {
    System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 捕获: ArithmeticException: 除数不能为零
}
try {
    ratio.applyAsDouble("x", "2");
} catch (NumberFormatException e) {
    System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 捕获: NumberFormatException: For input string: "x"
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.ToDoubleBiFunction#applyAsDouble}}

## 参见

- [`ToDoubleBiFunction`](../index.md) —— 这个接口的全部成员
- [`ToDoubleFunction`](../../ToDoubleFunction/index.md) —— 只接收一个参数的 `double` 产出函数
- [`BiFunction`](../../BiFunction/index.md) —— 泛型结果的双参数函数
