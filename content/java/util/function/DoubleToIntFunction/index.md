---
title: DoubleToIntFunction
compat: java.util.function.DoubleToIntFunction
---

# DoubleToIntFunction

**`DoubleToIntFunction`** 是接收一个 `double` 参数、产出一个 `int` 结果的函数式接口，是 `Function<Double, Integer>` 的 `double` 到 `int` 原始类型特化版本。

## 描述

用 `Function<Double, Integer>` 做浮点到整数的转换，入参要装箱成 `Double`，结果又要装箱成 `Integer`。`DoubleToIntFunction` 的入参和返回值都是原始类型，两端都没有装箱开销。

```java
public interface DoubleToIntFunction
```

它是函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.DoubleToIntFunction#applyAsInt}}，用 lambda 实现最直接：

```java
DoubleToIntFunction truncate = value -> (int) value;
int result = truncate.applyAsInt(3.9);   // 3
```

接口本身只规定形状，不做取整约定：截断、四舍五入、向下取整都由实现决定，例如 `Math::round` 的返回值是 `long`，需要自己再转成 `int`。常见写法 `(int) value` 是窄化转换：丢弃小数部分直接向零截断，`NaN` 得到 `0`，超出 `int` 范围的有限值饱和到 `Integer.MAX_VALUE` 或 `Integer.MIN_VALUE`。实现里抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/DoubleToIntFunction/DoubleToIntFunctionBasics.java#intro -->
```java
DoubleToIntFunction truncate = value -> (int) value;
DoubleToIntFunction round = value -> (int) Math.round(value);
System.out.println("truncate.applyAsInt(3.9): " + truncate.applyAsInt(3.9));
// => truncate.applyAsInt(3.9): 3
System.out.println("round.applyAsInt(3.9): " + round.applyAsInt(3.9));
// => round.applyAsInt(3.9): 4
```
<!-- /doctest -->

{{Members java.util.function.DoubleToIntFunction}}

## 版本兼容性

{{Compat java.util.function.DoubleToIntFunction}}

{{MemberCompat java.util.function.DoubleToIntFunction}}

## 参见

- [`Function`](../Function/index.md) —— 泛型版本 `Function<T, R>`
- [`IntToDoubleFunction`](../IntToDoubleFunction/index.md) —— 相反方向：接收 `int`、返回 `double`
- [`DoubleToLongFunction`](../DoubleToLongFunction/index.md) —— `double` 到 `long` 的同族接口
- [`DoubleUnaryOperator`](../DoubleUnaryOperator/index.md) —— `double` 到 `double` 的运算接口
- {{Jref java.util.function.DoubleToIntFunction#applyAsInt}} —— 本接口的函数式方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
