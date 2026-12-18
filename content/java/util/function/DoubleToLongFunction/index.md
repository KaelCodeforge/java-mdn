---
title: DoubleToLongFunction
compat: java.util.function.DoubleToLongFunction
---

# DoubleToLongFunction

**`DoubleToLongFunction`** 是接收一个 `double` 参数、产出一个 `long` 结果的函数式接口，是 `Function<Double, Long>` 的 `double` 到 `long` 原始类型特化版本。

## 描述

用 `Function<Double, Long>` 做浮点到整数的转换，入参要装箱成 `Double`，结果又要装箱成 `Long`。`DoubleToLongFunction` 的入参和返回值都是原始类型，两端都没有装箱开销；`long` 的范围足够容纳 `double` 能精确表示的整数，适合时间戳、纳秒等单位换算。

```java
public interface DoubleToLongFunction
```

它是函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.DoubleToLongFunction#applyAsLong}}，用 lambda 或方法引用实现最直接：

```java
DoubleToLongFunction milliseconds = value -> (long) (value * 1000);
long ms = milliseconds.applyAsLong(1.5);   // 1500
```

接口本身只规定形状，不做取整约定：截断、四舍五入都由实现决定，`Math::round` 的签名与它吻合，可以直接作为实现。常见写法 `(long) value` 是窄化转换：丢弃小数部分直接向零截断，`NaN` 得到 `0`，超出 `long` 范围的有限值饱和到 `Long.MAX_VALUE` 或 `Long.MIN_VALUE`。实现里抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/DoubleToLongFunction/DoubleToLongFunctionBasics.java#intro -->
```java
DoubleToLongFunction truncate = value -> (long) value;
DoubleToLongFunction round = Math::round;
System.out.println("truncate.applyAsLong(3.9): " + truncate.applyAsLong(3.9));
// => truncate.applyAsLong(3.9): 3
System.out.println("round.applyAsLong(3.5): " + round.applyAsLong(3.5));
// => round.applyAsLong(3.5): 4
```
<!-- /doctest -->

{{Members java.util.function.DoubleToLongFunction}}

## 版本兼容性

{{Compat java.util.function.DoubleToLongFunction}}

{{MemberCompat java.util.function.DoubleToLongFunction}}

## 参见

- [`Function`](../Function/index.md) —— 泛型版本 `Function<T, R>`
- [`LongToDoubleFunction`](../LongToDoubleFunction/index.md) —— 相反方向：接收 `long`、返回 `double`
- [`DoubleToIntFunction`](../DoubleToIntFunction/index.md) —— `double` 到 `int` 的同族接口
- [`ToLongFunction`](../ToLongFunction/index.md) —— 接收对象、返回 `long` 的泛型入参接口
- {{Jref java.util.function.DoubleToLongFunction#applyAsLong}} —— 本接口的函数式方法
- [`java.util`](../../index.md) —— 上层包 `java.util`
