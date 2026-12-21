---
title: reduce()
compat: java.util.stream.DoubleStream#reduce
---

# reduce()

```java
public abstract OptionalDouble reduce(java.util.function.DoubleBinaryOperator operation)
public abstract double reduce(double identity, java.util.function.DoubleBinaryOperator operation)
```

## 描述

`DoubleStream` 的 **`reduce`** 对流的元素执行规约，用结合性的累加函数把元素合并成一个结果；提供了带初始值和无初始值两种形式。

这是**终止操作**（terminal operation），不要求顺序执行。两种形式各有用途：

- `reduce(identity, operation)` 从一个初始值开始，等价于先取 `result = identity`，再对每个元素执行 `result = operation.applyAsDouble(result, element)`。初始值必须是累加函数的**单位元**：对任意 `x`，`operation.applyAsDouble(identity, x)` 都等于 `x`。
- `reduce(operation)` 不提供初始值，结果用 `OptionalDouble` 包起来；流为空时结果为空。累加函数必须是结合性的。

`operation` 必须是无干扰、无状态的函数。`sum`、`min`、`max`、`average` 都是规约的特例；规约在并行流上无需额外同步即可并行化。

## 参数

<dl class="api-list">
<dt><code>identity</code></dt>
<dd>累加函数的初始值（单位元），例如求和用 <code>0.0</code>、求积用 <code>1.0</code>；空流会直接返回它。</dd>
<dt><code>operation</code></dt>
<dd>结合性、无干扰、无状态的函数，接收当前累积值和下一个元素，返回合并后的新值。</dd>
</dl>

## 返回值

带 `identity` 的重载返回规约后的 `double` 值；空流时返回 `identity` 本身。无 `identity` 的重载返回 `OptionalDouble`：非空流为规约结果，空流为 `OptionalDouble.empty()`。

## 示例

**两种重载与空流**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob027.java#reduce-basic -->
```java
System.out.println("带 identity 求和: " + DoubleStream.of(1.0, 2.0, 3.0).reduce(0.0, Double::sum));
// => 带 identity 求和: 6.0
System.out.println("空流带 identity: " + DoubleStream.empty().reduce(10.0, Double::sum));
// => 空流带 identity: 10.0
System.out.println("无 identity 非空: " + DoubleStream.of(1.0, 2.0, 3.0).reduce(Double::sum));
// => 无 identity 非空: OptionalDouble[6.0]
System.out.println("无 identity 空流: " + DoubleStream.empty().reduce(Double::sum));
// => 无 identity 空流: OptionalDouble.empty
System.out.println("用 reduce 求最大值: " + DoubleStream.of(2.0, 7.0, 4.0).reduce(Double::max));
// => 用 reduce 求最大值: OptionalDouble[7.0]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#reduce-DoubleBinaryOperator, java.util.stream.DoubleStream#reduce-double-DoubleBinaryOperator}}

## 参见

- {{Jref java.util.stream.DoubleStream#sum}} —— 求和的特例
- {{Jref java.util.stream.DoubleStream#min}} —— 求最小值的特例
- {{Jref java.util.stream.DoubleStream#max}} —— 求最大值的特例
- {{Jref java.util.stream.DoubleStream#average}} —— 求平均值的特例
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
